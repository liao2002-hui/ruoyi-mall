/**
 * 文件名称: MobileLoginServiceImpl.java
 * 作者: Codex
 * 创建日期: 2026-04-09
 * 文件描述: 会员端登录、注册、验证码与短信验证码服务实现。
 */
package com.ruoyi.user.service.impl;

import com.google.code.kaptcha.Producer;
import com.ruoyi.common.core.constant.CacheConstants;
import com.ruoyi.common.core.constant.Constants;
import com.ruoyi.common.core.exception.ServiceException;
import com.ruoyi.common.core.utils.StringUtils;
import com.ruoyi.common.core.utils.uuid.IdUtils;
import com.ruoyi.common.redis.service.RedisService;
import com.ruoyi.common.security.utils.SecurityUtils;
import com.ruoyi.user.domain.User;
import com.ruoyi.user.domain.dto.MobileLoginDTO;
import com.ruoyi.user.domain.dto.MobileRegisterDTO;
import com.ruoyi.user.domain.vo.MobileCaptchaVO;
import com.ruoyi.user.domain.vo.MobileLoginVO;
import com.ruoyi.user.mapper.UserMapper;
import com.ruoyi.user.service.IMobileLoginService;
import com.ruoyi.user.service.MobileTokenService;
import jakarta.annotation.Resource;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Base64;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.imageio.ImageIO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.FastByteArrayOutputStream;

/**
 * 移动端登录服务实现。
 *
 * 核心功能:
 * 1. 处理会员账号密码登录。
 * 2. 处理会员注册与自动登录。
 * 3. 提供图形验证码与短信验证码能力。
 */
@Service
public class MobileLoginServiceImpl implements IMobileLoginService
{
    private static final Logger log = LoggerFactory.getLogger(MobileLoginServiceImpl.class);

    private final UserMapper userMapper;

    private final MobileTokenService mobileTokenService;

    private final RedisService redisService;

    @Resource(name = "captchaProducer")
    private Producer captchaProducer;

    public MobileLoginServiceImpl(UserMapper userMapper, MobileTokenService mobileTokenService, RedisService redisService)
    {
        this.userMapper = userMapper;
        this.mobileTokenService = mobileTokenService;
        this.redisService = redisService;
    }

    /**
     * 会员账号密码登录。
     *
     * @param loginDTO 登录请求参数
     * @return 登录结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public MobileLoginVO loginByUsername(MobileLoginDTO loginDTO)
    {
        // 先校验验证码，再校验用户状态和密码，避免无效请求直接落到账号体系。
        validateCaptcha(loginDTO.getUuid(), loginDTO.getCode());

        User user = userMapper.selectUserByUsername(loginDTO.getUsername());
        if (user == null || user.getDeletedAt() != null)
        {
            throw new ServiceException("用户名或密码错误");
        }
        if (!Long.valueOf(1L).equals(user.getStatus()))
        {
            throw new ServiceException("账号已被禁用，无法登录");
        }
        if (!SecurityUtils.matchesPassword(loginDTO.getPassword(), user.getPassword()))
        {
            throw new ServiceException("用户名或密码错误");
        }

        updateLastLoginInfo(user);
        return buildMobileLoginVO(mobileTokenService.createToken(user), user);
    }

    /**
     * 注册会员并自动登录。
     *
     * @param registerDTO 注册请求参数
     * @return 登录结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public MobileLoginVO registerByUsername(MobileRegisterDTO registerDTO)
    {
        // 注册流程需要同时保证验证码、用户名和手机号三个维度的合法性。
        validateCaptcha(registerDTO.getUuid(), registerDTO.getCode());

        if (!registerDTO.getPassword().equals(registerDTO.getConfirmPassword()))
        {
            throw new ServiceException("两次输入的密码不一致");
        }

        User existingUser = userMapper.selectUserByUsername(registerDTO.getUsername());
        if (existingUser != null && existingUser.getDeletedAt() == null)
        {
            throw new ServiceException("用户名已被注册");
        }

        if (StringUtils.isNotEmpty(registerDTO.getMobile()))
        {
            User existingMobileUser = userMapper.selectUserByMobile(registerDTO.getMobile());
            if (existingMobileUser != null && existingMobileUser.getDeletedAt() == null)
            {
                throw new ServiceException("手机号已被注册");
            }
        }

        User newUser = new User();
        newUser.setId(IdUtils.fastSimpleUUID());
        newUser.setUsername(registerDTO.getUsername());
        newUser.setPassword(SecurityUtils.encryptPassword(registerDTO.getPassword()));
        newUser.setMobile(registerDTO.getMobile());
        newUser.setNickname("用户" + registerDTO.getUsername());
        newUser.setRegisterType(1L);
        newUser.setStatus(1L);
        newUser.setCreatedAt(new Date());
        newUser.setUpdatedAt(new Date());

        if (userMapper.insertUser(newUser) <= 0)
        {
            throw new ServiceException("注册失败，请稍后重试");
        }

        updateLastLoginInfo(newUser);
        return buildMobileLoginVO(mobileTokenService.createToken(newUser), newUser);
    }

    /**
     * 生成图形验证码。
     *
     * @return 包含 uuid 和验证码图片的响应对象
     */
    @Override
    public MobileCaptchaVO getCaptchaImage()
    {
        String uuid = IdUtils.simpleUUID();
        String verifyKey = CacheConstants.CAPTCHA_CODE_KEY + uuid;

        String code = captchaProducer.createText();
        BufferedImage image = captchaProducer.createImage(code);
        redisService.setCacheObject(verifyKey, code, Constants.CAPTCHA_EXPIRATION, TimeUnit.MINUTES);

        FastByteArrayOutputStream os = new FastByteArrayOutputStream();
        try
        {
            ImageIO.write(image, "jpg", os);
        }
        catch (IOException e)
        {
            log.error("验证码图片生成失败", e);
            throw new ServiceException("验证码生成失败");
        }

        String base64Img = "data:image/jpg;base64," + Base64.getEncoder().encodeToString(os.toByteArray());
        return new MobileCaptchaVO(uuid, base64Img, Constants.CAPTCHA_EXPIRATION);
    }

    /**
     * 生成短信验证码并写入 Redis。
     *
     * @param phoneNumber 手机号
     * @return 提示信息
     */
    @Override
    public String getVerificationCode(String phoneNumber)
    {
        if (StringUtils.isEmpty(phoneNumber))
        {
            throw new ServiceException("手机号不能为空");
        }
        if (!phoneNumber.matches("^1[3-9]\\d{9}$"))
        {
            throw new ServiceException("手机号格式不正确");
        }

        String verificationCode = generateVerificationCode();
        String cacheKey = CacheConstants.CAPTCHA_CODE_KEY + "sms:" + phoneNumber;
        redisService.setCacheObject(cacheKey, verificationCode, 15L, TimeUnit.MINUTES);
        log.info("短信验证码已生成，phoneNumber: {}, code: {}", phoneNumber, verificationCode);
        return "验证码已发送，请注意查收";
    }

    /**
     * 更新会员最后登录时间。
     *
     * @param user 当前会员
     */
    private void updateLastLoginInfo(User user)
    {
        user.setLastLoginAt(new Date());
        user.setUpdatedAt(new Date());
        userMapper.updateUser(user);
    }

    /**
     * 生成 4 位数字短信验证码。
     *
     * @return 验证码
     */
    private String generateVerificationCode()
    {
        return String.valueOf((int) ((Math.random() * 9 + 1) * 1000));
    }

    /**
     * 校验图形验证码。
     *
     * @param uuid 验证码唯一标识
     * @param code 用户输入验证码
     */
    private void validateCaptcha(String uuid, String code)
    {
        if (StringUtils.isEmpty(code))
        {
            throw new ServiceException("验证码不能为空");
        }

        String verifyKey = CacheConstants.CAPTCHA_CODE_KEY + StringUtils.nvl(uuid, "");
        String captcha = redisService.getCacheObject(verifyKey);
        if (captcha == null)
        {
            throw new ServiceException("验证码已过期，请重新获取");
        }

        // 验证码采用一次性消费策略，读取后立即删除，避免重复提交重放。
        redisService.deleteObject(verifyKey);
        if (!code.equalsIgnoreCase(captcha))
        {
            throw new ServiceException("验证码错误");
        }
    }

    /**
     * 组装移动端登录响应。
     *
     * @param token JWT token
     * @param user 当前会员
     * @return 登录响应
     */
    private MobileLoginVO buildMobileLoginVO(String token, User user)
    {
        MobileLoginVO loginVO = new MobileLoginVO();
        loginVO.setToken(token);
        loginVO.setUserId(user.getId());
        loginVO.setUsername(user.getUsername());
        loginVO.setNickname(user.getNickname());
        loginVO.setMobile(user.getMobile());
        loginVO.setAvatar(user.getAvatar());
        loginVO.setGender(user.getGender());
        loginVO.setMemberLevelId(user.getMemberLevelId());
        return loginVO;
    }
}

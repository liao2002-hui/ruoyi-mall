/**
 * 文件名称: MobileTokenService.java
 * 作者: Codex
 * 创建日期: 2026-04-09
 * 文件描述: 会员端 JWT 与 Redis 登录态处理服务。
 */
package com.ruoyi.user.service;

import com.ruoyi.common.core.constant.CacheConstants;
import com.ruoyi.common.core.constant.SecurityConstants;
import com.ruoyi.common.core.utils.JwtUtils;
import com.ruoyi.common.core.utils.StringUtils;
import com.ruoyi.common.core.utils.ip.IpUtils;
import com.ruoyi.common.core.utils.uuid.IdUtils;
import com.ruoyi.common.redis.service.RedisService;
import com.ruoyi.system.api.domain.SysUser;
import com.ruoyi.system.api.model.LoginUser;
import com.ruoyi.user.domain.User;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.springframework.stereotype.Component;

/**
 * 会员端 token 处理，兼容现有网关与 HeaderInterceptor。
 *
 * 核心功能:
 * 1. 为会员端用户生成 JWT。
 * 2. 将登录态写入 Redis，供网关与拦截器统一读取。
 */
@Component
public class MobileTokenService
{
    private final RedisService redisService;

    public MobileTokenService(RedisService redisService)
    {
        this.redisService = redisService;
    }

    /**
     * 为会员用户生成登录 token。
     *
     * @param user 会员用户实体
     * @return JWT 字符串
     */
    public String createToken(User user)
    {
        String tokenKey = IdUtils.fastUUID();

        LoginUser loginUser = buildLoginUser(tokenKey, user);
        refreshToken(loginUser);

        Map<String, Object> claimsMap = new HashMap<>();
        claimsMap.put(SecurityConstants.USER_KEY, tokenKey);
        claimsMap.put(SecurityConstants.DETAILS_USER_ID, user.getId());
        claimsMap.put(SecurityConstants.DETAILS_USERNAME, user.getUsername());
        return JwtUtils.createToken(claimsMap);
    }

    /**
     * 构造拦截器可识别的登录用户对象。
     *
     * @param tokenKey Redis token key
     * @param user 会员用户
     * @return 登录用户对象
     */
    private LoginUser buildLoginUser(String tokenKey, User user)
    {
        LoginUser loginUser = new LoginUser();
        loginUser.setToken(tokenKey);
        loginUser.setUsername(user.getUsername());
        loginUser.setIpaddr(IpUtils.getIpAddr());
        loginUser.setUserid(parseUserId(user.getId()));

        SysUser sysUser = new SysUser();
        sysUser.setUserId(parseUserId(user.getId()));
        sysUser.setUserName(user.getUsername());
        sysUser.setNickName(user.getNickname());
        sysUser.setEmail(user.getEmail());
        sysUser.setPhonenumber(user.getMobile());
        sysUser.setAvatar(user.getAvatar());
        sysUser.setPassword(user.getPassword());
        sysUser.setStatus(Long.valueOf(1L).equals(user.getStatus()) ? "0" : "1");
        loginUser.setSysUser(sysUser);
        return loginUser;
    }

    /**
     * 刷新 Redis 中的登录态有效期。
     *
     * @param loginUser 当前登录用户
     */
    private void refreshToken(LoginUser loginUser)
    {
        loginUser.setLoginTime(System.currentTimeMillis());
        loginUser.setExpireTime(loginUser.getLoginTime() + CacheConstants.EXPIRATION * 60 * 1000);
        redisService.setCacheObject(getTokenKey(loginUser.getToken()), loginUser, CacheConstants.EXPIRATION, TimeUnit.MINUTES);
    }

    /**
     * 获取 Redis 登录态 key。
     *
     * @param token token 唯一键
     * @return Redis key
     */
    private String getTokenKey(String token)
    {
        return CacheConstants.LOGIN_TOKEN_KEY + token;
    }

    /**
     * 将字符串主键尝试转换为 Long。
     *
     * @param userId 用户主键字符串
     * @return 可转换时返回 Long，否则返回 null
     */
    private Long parseUserId(String userId)
    {
        if (StringUtils.isEmpty(userId) || !userId.matches("\\d+"))
        {
            return null;
        }
        return Long.valueOf(userId);
    }
}

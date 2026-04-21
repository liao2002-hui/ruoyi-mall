package com.ruoyi.user.service;


import com.ruoyi.user.domain.dto.MobileLoginDTO;
import com.ruoyi.user.domain.dto.MobileRegisterDTO;
import com.ruoyi.user.domain.vo.MobileCaptchaVO;
import com.ruoyi.user.domain.vo.MobileLoginVO;

/**
 * 移动端登录Service接口
 *
 * @author liaohui
 */
public interface IMobileLoginService
{

    /**
     * 用户名密码登录
     * <p>
     * 流程：
     * 1. 验证图形验证码
     * 2. 根据用户名查询用户
     * 3. 验证密码是否正确
     * 4. 检查用户状态
     * 5. 生成JWT token并存入Redis
     * 6. 返回登录信息
     *
     * @param loginDTO 登录请求（用户名、密码、验证码）
     * @return 登录响应（包含token和用户信息）
     */
    MobileLoginVO loginByUsername(MobileLoginDTO loginDTO);

    /**
     * 用户注册
     * <p>
     * 流程：
     * 1. 验证图形验证码
     * 2. 校验两次密码是否一致
     * 3. 检查用户名、手机号唯一性
     * 4. 加密密码并创建用户
     * 5. 自动登录并生成JWT token
     * 6. 返回登录信息
     *
     * @param registerDTO 注册请求（用户名、密码、手机号、验证码）
     * @return 登录响应（包含token和用户信息）
     */
    MobileLoginVO registerByUsername(MobileRegisterDTO registerDTO);

    /**
     * 获取图形验证码
     * <p>
     * 流程：
     * 1. 生成UUID作为验证码唯一标识
     * 2. 生成数学运算或字符验证码图片
     * 3. 将验证码答案存入Redis（2分钟过期）
     * 4. 返回Base64编码的图片和UUID
     *
     * @return 验证码响应（uuid和base64图片）
     */
    MobileCaptchaVO getCaptchaImage();

    /**
     * 获取手机短信验证码
     * @param phoneNumber 手机号码
     * @return 验证码
     */
    String getVerificationCode(String phoneNumber);
}

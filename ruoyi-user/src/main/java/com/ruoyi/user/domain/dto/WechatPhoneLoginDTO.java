package com.ruoyi.user.domain.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * 微信手机号登录DTO
 *
 * @author liaohui
 */
public class WechatPhoneLoginDTO
{
    /**
     * 微信授权返回的code
     */
    @NotBlank(message = "code不能为空")
    private String code;

    public String getCode()
    {
        return code;
    }

    public void setCode(String code)
    {
        this.code = code;
    }

    @Override
    public String toString()
    {
        return "WechatPhoneLoginDTO{" +
                "code='" + code + '\'' +
                '}';
    }
}

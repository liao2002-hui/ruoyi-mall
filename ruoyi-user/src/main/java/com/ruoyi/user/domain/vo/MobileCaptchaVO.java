package com.ruoyi.user.domain.vo;
/**
 * 移动端验证码响应VO
 *
 * @author liaohui
 */
public class MobileCaptchaVO
{
    /**
     * 验证码唯一标识
     */
    private String uuid;

    /**
     * 验证码图片Base64编码
     */
    private String img;

    /**
     * 验证码过期时间（分钟）
     */
    private Long expireTime;

    public MobileCaptchaVO()
    {
    }

    public MobileCaptchaVO(String uuid, String img, Long expireTime)
    {
        this.uuid = uuid;
        this.img = img;
        this.expireTime = expireTime;
    }

    public String getUuid()
    {
        return uuid;
    }

    public void setUuid(String uuid)
    {
        this.uuid = uuid;
    }

    public String getImg()
    {
        return img;
    }

    public void setImg(String img)
    {
        this.img = img;
    }

    public Long getExpireTime()
    {
        return expireTime;
    }

    public void setExpireTime(Long expireTime)
    {
        this.expireTime = expireTime;
    }

    @Override
    public String toString()
    {
        return "MobileCaptchaVO{" +
                "uuid='" + uuid + '\'' +
                ", img='[BASE64]'" +
                ", expireTime=" + expireTime +
                '}';
    }
}

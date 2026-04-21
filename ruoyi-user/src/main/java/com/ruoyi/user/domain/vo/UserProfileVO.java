package com.ruoyi.user.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;

/**
 * 用户个人信息响应
 *
 * @author liaohui
 */
public class UserProfileVO
{
    /** 用户ID */
    private String id;

    /** 用户名 */
    private String username;

    /** 手机号 */
    private String mobile;

    /** 邮箱 */
    private String email;

    /** 昵称 */
    private String nickname;

    /** 头像URL */
    private String avatar;

    /** 性别: 0-未知, 1-男, 2-女 */
    private Long gender;

    /** 生日 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date birthday;

    /** 真实姓名 */
    private String realName;

    /** 实名认证状态: 0-未认证, 1-已认证 */
    private Long realNameAuth;

    /** 注册方式: 1-账号密码, 2-手机号, 3-微信, 4-QQ, 5-支付宝, 6-Apple ID */
    private Long registerType;

    /** 会员等级ID */
    private String memberLevelId;

    /** 状态: 0-禁用, 1-正常 */
    private Long status;

    /** 最后登录时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date lastLoginAt;

    /** 注册时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createdAt;

    public String getId()
    {
        return id;
    }

    public void setId(String id)
    {
        this.id = id;
    }

    public String getUsername()
    {
        return username;
    }

    public void setUsername(String username)
    {
        this.username = username;
    }

    public String getMobile()
    {
        return mobile;
    }

    public void setMobile(String mobile)
    {
        this.mobile = mobile;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public String getNickname()
    {
        return nickname;
    }

    public void setNickname(String nickname)
    {
        this.nickname = nickname;
    }

    public String getAvatar()
    {
        return avatar;
    }

    public void setAvatar(String avatar)
    {
        this.avatar = avatar;
    }

    public Long getGender()
    {
        return gender;
    }

    public void setGender(Long gender)
    {
        this.gender = gender;
    }

    public Date getBirthday()
    {
        return birthday;
    }

    public void setBirthday(Date birthday)
    {
        this.birthday = birthday;
    }

    public String getRealName()
    {
        return realName;
    }

    public void setRealName(String realName)
    {
        this.realName = realName;
    }

    public Long getRealNameAuth()
    {
        return realNameAuth;
    }

    public void setRealNameAuth(Long realNameAuth)
    {
        this.realNameAuth = realNameAuth;
    }

    public Long getRegisterType()
    {
        return registerType;
    }

    public void setRegisterType(Long registerType)
    {
        this.registerType = registerType;
    }

    public String getMemberLevelId()
    {
        return memberLevelId;
    }

    public void setMemberLevelId(String memberLevelId)
    {
        this.memberLevelId = memberLevelId;
    }

    public Long getStatus()
    {
        return status;
    }

    public void setStatus(Long status)
    {
        this.status = status;
    }

    public Date getLastLoginAt()
    {
        return lastLoginAt;
    }

    public void setLastLoginAt(Date lastLoginAt)
    {
        this.lastLoginAt = lastLoginAt;
    }

    public Date getCreatedAt()
    {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt)
    {
        this.createdAt = createdAt;
    }
}

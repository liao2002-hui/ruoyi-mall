package com.ruoyi.user.domain.vo;

/**
 * 移动端登录响应VO
 *
 * @author liaohui
 */
public class MobileLoginVO
{
    /**
     * 访问令牌
     */
    private String token;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 昵称
     */
    private String nickname;

    /**
     * 手机号
     */
    private String mobile;

    /**
     * 头像
     */
    private String avatar;

    /**
     * 性别：0-未知，1-男，2-女
     */
    private Long gender;

    /**
     * 会员等级ID
     */
    private String memberLevelId;

    public String getToken()
    {
        return token;
    }

    public void setToken(String token)
    {
        this.token = token;
    }

    public String getUserId()
    {
        return userId;
    }

    public void setUserId(String userId)
    {
        this.userId = userId;
    }

    public String getUsername()
    {
        return username;
    }

    public void setUsername(String username)
    {
        this.username = username;
    }

    public String getNickname()
    {
        return nickname;
    }

    public void setNickname(String nickname)
    {
        this.nickname = nickname;
    }

    public String getMobile()
    {
        return mobile;
    }

    public void setMobile(String mobile)
    {
        this.mobile = mobile;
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

    public String getMemberLevelId()
    {
        return memberLevelId;
    }

    public void setMemberLevelId(String memberLevelId)
    {
        this.memberLevelId = memberLevelId;
    }

    @Override
    public String toString()
    {
        return "MobileLoginVO{" +
                "token='" + token + '\'' +
                ", userId='" + userId + '\'' +
                ", username='" + username + '\'' +
                ", nickname='" + nickname + '\'' +
                ", mobile='" + mobile + '\'' +
                ", avatar='" + avatar + '\'' +
                ", gender=" + gender +
                ", memberLevelId=" + memberLevelId +
                '}';
    }
}

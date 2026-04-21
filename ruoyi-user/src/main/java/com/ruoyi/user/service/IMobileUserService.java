package com.ruoyi.user.service;


import com.ruoyi.user.domain.dto.UserProfileUpdateDTO;
import com.ruoyi.user.domain.vo.UserProfileVO;

/**
 * 移动端用户服务接口
 *
 * @author liao
 */
public interface IMobileUserService
{
    /**
     * 获取当前用户资料
     *
     * @param userId 用户ID
     * @return 用户资料
     */
    UserProfileVO getProfile(String userId);

    /**
     * 更新用户信息
     *
     * @param userId 用户ID
     * @param dto 更新信息
     * @return 影响行数
     */
    int updateProfile(String userId, UserProfileUpdateDTO dto);
}

/**
 * 文件名称: MobileUserServiceImpl.java
 * 作者: Codex
 * 创建日期: 2026-04-09
 * 文件描述: 会员资料查询与更新服务实现。
 */
package com.ruoyi.user.service.impl;

import com.ruoyi.common.core.exception.ServiceException;
import com.ruoyi.user.domain.User;
import com.ruoyi.user.domain.dto.UserProfileUpdateDTO;
import com.ruoyi.user.domain.vo.UserProfileVO;
import com.ruoyi.user.mapper.UserMapper;
import com.ruoyi.user.service.IMobileUserService;
import java.util.Date;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 移动端用户服务实现。
 *
 * 核心功能:
 * 1. 查询当前会员资料。
 * 2. 更新当前会员基础资料。
 */
@Service
public class MobileUserServiceImpl implements IMobileUserService
{
    @Autowired
    private UserMapper userMapper;

    /**
     * 获取当前会员资料。
     *
     * @param userId 当前会员 ID
     * @return 会员资料
     */
    @Override
    public UserProfileVO getProfile(String userId)
    {
        User user = userMapper.selectUserById(userId);
        if (user == null || user.getDeletedAt() != null)
        {
            throw new ServiceException("用户不存在");
        }

        UserProfileVO profileVO = new UserProfileVO();
        BeanUtils.copyProperties(user, profileVO);
        return profileVO;
    }

    /**
     * 更新当前会员资料。
     *
     * @param userId 当前会员 ID
     * @param dto 更新请求
     * @return 影响行数
     */
    @Override
    public int updateProfile(String userId, UserProfileUpdateDTO dto)
    {
        User existUser = userMapper.selectUserById(userId);
        if (existUser == null || existUser.getDeletedAt() != null)
        {
            throw new ServiceException("用户不存在");
        }

        User user = new User();
        user.setId(userId);
        user.setNickname(dto.getNickname());
        user.setAvatar(dto.getAvatar());
        user.setGender(dto.getGender());
        user.setBirthday(dto.getBirthday());
        user.setEmail(dto.getEmail());
        user.setRealName(dto.getRealName());
        user.setUpdatedAt(new Date());
        return userMapper.updateUser(user);
    }
}

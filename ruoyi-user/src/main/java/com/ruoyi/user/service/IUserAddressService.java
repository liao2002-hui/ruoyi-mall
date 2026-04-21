package com.ruoyi.user.service;

import com.ruoyi.user.domain.dto.AddressAddDTO;
import com.ruoyi.user.domain.dto.AddressUpdateDTO;
import com.ruoyi.user.domain.vo.AddressVO;

import java.util.List;

/**
 * 用户收货地址 Service 接口
 *
 * @author liaohui
 * @since 2025-02-14
 */
public interface IUserAddressService
{

    /**
     * 获取用户地址列表
     *
     * @param userId 用户ID
     * @return 地址列表
     */
    List<AddressVO> getAddressList(String userId);

    /**
     * 获取用户默认地址
     *
     * @param userId 用户ID
     * @return 默认地址，无则返回null
     */
    AddressVO getDefaultAddress(String userId);

    /**
     * 根据ID获取地址详情
     *
     * @param userId 用户ID
     * @param addressId 地址ID
     * @return 地址详情
     */
    AddressVO getAddressById(String userId, Long addressId);

    /**
     * 添加收货地址
     *
     * @param userId 用户ID
     * @param dto 地址信息
     * @return 新地址ID
     */
    Long addAddress(String userId, AddressAddDTO dto);

    /**
     * 更新收货地址
     *
     * @param userId 用户ID
     * @param addressId 地址ID
     * @param dto 地址信息
     * @return 是否成功
     */
    boolean updateAddress(String userId, Long addressId, AddressUpdateDTO dto);

    /**
     * 删除收货地址
     *
     * @param userId 用户ID
     * @param addressId 地址ID
     * @return 是否成功
     */
    boolean deleteAddress(String userId, Long addressId);

    /**
     * 设置默认地址
     *
     * @param userId 用户ID
     * @param addressId 地址ID
     * @return 是否成功
     */
    boolean setDefaultAddress(String userId, Long addressId);
}

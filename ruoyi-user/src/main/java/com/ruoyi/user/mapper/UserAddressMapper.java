package com.ruoyi.user.mapper;

import com.ruoyi.user.domain.UserAddress;
import com.ruoyi.user.domain.vo.AddressVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户收货地址 Mapper 接口
 *
 * @author liaohui
 * @since 2025-02-14
 */
public interface UserAddressMapper
{

    /**
     * 插入收货地址
     *
     * @param address 地址对象
     * @return 影响行数
     */
    int insertAddress(UserAddress address);

    /**
     * 根据ID查询地址
     *
     * @param id 地址ID
     * @return 地址对象
     */
    UserAddress selectAddressById(@Param("id") Long id);

    /**
     * 查询用户地址列表（排除已删除）
     *
     * @param userId 用户ID
     * @return 地址列表
     */
    List<AddressVO> selectAddressByUserId(@Param("userId") String userId);

    /**
     * 查询用户默认地址
     *
     * @param userId 用户ID
     * @return 默认地址
     */
    AddressVO selectDefaultAddressByUserId(@Param("userId") String userId);

    /**
     * 更新地址
     *
     * @param address 地址对象
     * @return 影响行数
     */
    int updateAddress(UserAddress address);

    /**
     * 软删除地址
     *
     * @param id 地址ID
     * @return 影响行数
     */
    int deleteAddressById(@Param("id") Long id);

    /**
     * 取消用户所有默认地址
     *
     * @param userId 用户ID
     * @return 影响行数
     */
    int clearDefaultByUserId(@Param("userId") String userId);

    /**
     * 设置默认地址
     *
     * @param id 地址ID
     * @return 影响行数
     */
    int setDefaultById(@Param("id") Long id);

    /**
     * 统计用户地址数量
     *
     * @param userId 用户ID
     * @return 地址数量
     */
    int countByUserId(@Param("userId") String userId);
}

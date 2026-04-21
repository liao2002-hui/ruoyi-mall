/**
 * 文件名称: UserAddressServiceImpl.java
 * 作者: Codex
 * 创建日期: 2026-04-09
 * 文件描述: 会员收货地址管理服务实现。
 */
package com.ruoyi.user.service.impl;

import com.ruoyi.common.core.exception.ServiceException;
import com.ruoyi.user.domain.UserAddress;
import com.ruoyi.user.domain.dto.AddressAddDTO;
import com.ruoyi.user.domain.dto.AddressUpdateDTO;
import com.ruoyi.user.domain.vo.AddressVO;
import com.ruoyi.user.mapper.UserAddressMapper;
import com.ruoyi.user.service.IUserAddressService;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 用户收货地址服务实现。
 *
 * 核心功能:
 * 1. 查询地址列表与默认地址。
 * 2. 新增、修改、删除收货地址。
 * 3. 设置默认地址并处理删除默认地址后的补位逻辑。
 */
@Service
public class UserAddressServiceImpl implements IUserAddressService
{
    private static final Logger log = LoggerFactory.getLogger(UserAddressServiceImpl.class);

    private static final int MAX_ADDRESS_COUNT = 20;

    @Autowired
    private UserAddressMapper addressMapper;

    /**
     * 查询会员地址列表。
     *
     * @param userId 会员 ID
     * @return 地址列表
     */
    @Override
    public List<AddressVO> getAddressList(String userId)
    {
        return addressMapper.selectAddressByUserId(userId);
    }

    /**
     * 查询会员默认地址。
     *
     * @param userId 会员 ID
     * @return 默认地址
     */
    @Override
    public AddressVO getDefaultAddress(String userId)
    {
        return addressMapper.selectDefaultAddressByUserId(userId);
    }

    /**
     * 查询指定地址详情。
     *
     * @param userId 会员 ID
     * @param addressId 地址 ID
     * @return 地址详情
     */
    @Override
    public AddressVO getAddressById(String userId, Long addressId)
    {
        UserAddress address = assertOwnedAddress(userId, addressId);
        AddressVO vo = new AddressVO();
        BeanUtils.copyProperties(address, vo);
        return vo;
    }

    /**
     * 新增收货地址。
     *
     * @param userId 会员 ID
     * @param dto 地址新增请求
     * @return 新增地址 ID
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long addAddress(String userId, AddressAddDTO dto)
    {
        log.info("添加收货地址，userId: {}, consignee: {}", userId, dto.getConsignee());

        int count = addressMapper.countByUserId(userId);
        if (count >= MAX_ADDRESS_COUNT)
        {
            throw new ServiceException("最多只能添加" + MAX_ADDRESS_COUNT + "个收货地址");
        }

        Integer isDefault = dto.getIsDefault();

        // 新增地址时需要统一处理默认地址状态，避免出现同一用户多个默认地址。
        if (Integer.valueOf(1).equals(isDefault))
        {
            addressMapper.clearDefaultByUserId(userId);
        }
        else if (count == 0)
        {
            isDefault = 1;
        }
        else
        {
            isDefault = 0;
        }

        UserAddress address = new UserAddress();
        address.setUserId(userId);
        address.setConsignee(dto.getConsignee());
        address.setMobile(dto.getMobile());
        address.setProvince(dto.getProvince());
        address.setCity(dto.getCity());
        address.setDistrict(dto.getDistrict());
        address.setAddress(dto.getAddress());
        address.setPostcode(dto.getPostcode());
        address.setIsDefault(isDefault);
        address.setTag(dto.getTag());

        if (addressMapper.insertAddress(address) <= 0)
        {
            throw new ServiceException("添加地址失败");
        }
        return address.getId();
    }

    /**
     * 更新收货地址。
     *
     * @param userId 会员 ID
     * @param addressId 地址 ID
     * @param dto 地址更新请求
     * @return 是否更新成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateAddress(String userId, Long addressId, AddressUpdateDTO dto)
    {
        log.info("更新收货地址，userId: {}, addressId: {}", userId, addressId);
        assertOwnedAddress(userId, addressId);

        if (Integer.valueOf(1).equals(dto.getIsDefault()))
        {
            addressMapper.clearDefaultByUserId(userId);
        }

        UserAddress address = new UserAddress();
        address.setId(addressId);
        address.setConsignee(dto.getConsignee());
        address.setMobile(dto.getMobile());
        address.setProvince(dto.getProvince());
        address.setCity(dto.getCity());
        address.setDistrict(dto.getDistrict());
        address.setAddress(dto.getAddress());
        address.setPostcode(dto.getPostcode());
        address.setIsDefault(dto.getIsDefault());
        address.setTag(dto.getTag());
        return addressMapper.updateAddress(address) > 0;
    }

    /**
     * 删除收货地址。
     *
     * @param userId 会员 ID
     * @param addressId 地址 ID
     * @return 是否删除成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteAddress(String userId, Long addressId)
    {
        log.info("删除收货地址，userId: {}, addressId: {}", userId, addressId);
        UserAddress address = assertOwnedAddress(userId, addressId);
        int rows = addressMapper.deleteAddressById(addressId);

        // 删除默认地址后，将最新的一条剩余地址补为默认地址，避免用户默认地址为空。
        if (rows > 0 && Integer.valueOf(1).equals(address.getIsDefault()))
        {
            List<AddressVO> remaining = addressMapper.selectAddressByUserId(userId);
            if (!remaining.isEmpty())
            {
                addressMapper.setDefaultById(remaining.get(0).getId());
            }
        }
        return rows > 0;
    }

    /**
     * 设置默认收货地址。
     *
     * @param userId 会员 ID
     * @param addressId 地址 ID
     * @return 是否设置成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean setDefaultAddress(String userId, Long addressId)
    {
        log.info("设置默认地址，userId: {}, addressId: {}", userId, addressId);
        assertOwnedAddress(userId, addressId);
        addressMapper.clearDefaultByUserId(userId);
        return addressMapper.setDefaultById(addressId) > 0;
    }

    /**
     * 校验地址归属权。
     *
     * @param userId 会员 ID
     * @param addressId 地址 ID
     * @return 地址实体
     */
    private UserAddress assertOwnedAddress(String userId, Long addressId)
    {
        UserAddress address = addressMapper.selectAddressById(addressId);
        if (address == null)
        {
            throw new ServiceException("地址不存在");
        }
        if (!userId.equals(address.getUserId()))
        {
            throw new ServiceException("无权操作该地址");
        }
        return address;
    }
}

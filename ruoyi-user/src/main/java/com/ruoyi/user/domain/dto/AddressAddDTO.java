package com.ruoyi.user.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

/**
 * 添加收货地址 DTO
 *
 * @author liaohui
 * @since 2025-02-14
 */
public class AddressAddDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 收货人 */
    @NotBlank(message = "收货人不能为空")
    @Size(max = 50, message = "收货人长度不能超过50个字符")
    private String consignee;

    /** 联系电话 */
    @NotBlank(message = "联系电话不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String mobile;

    /** 省 */
    @NotBlank(message = "省份不能为空")
    @Size(max = 50, message = "省份长度不能超过50个字符")
    private String province;

    /** 市 */
    @NotBlank(message = "城市不能为空")
    @Size(max = 50, message = "城市长度不能超过50个字符")
    private String city;

    /** 区/县 */
    @NotBlank(message = "区/县不能为空")
    @Size(max = 50, message = "区/县长度不能超过50个字符")
    private String district;

    /** 详细地址 */
    @NotBlank(message = "详细地址不能为空")
    @Size(max = 200, message = "详细地址长度不能超过200个字符")
    private String address;

    /** 邮编（可选） */
    @Size(max = 10, message = "邮编长度不能超过10个字符")
    private String postcode;

    /** 是否设为默认: 0-否, 1-是 */
    private Integer isDefault;

    /** 地址标签: 家/公司/学校（可选） */
    @Size(max = 20, message = "标签长度不能超过20个字符")
    private String tag;

    public String getConsignee() {
        return consignee;
    }

    public void setConsignee(String consignee) {
        this.consignee = consignee;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPostcode() {
        return postcode;
    }

    public void setPostcode(String postcode) {
        this.postcode = postcode;
    }

    public Integer getIsDefault() {
        return isDefault;
    }

    public void setIsDefault(Integer isDefault) {
        this.isDefault = isDefault;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }
}

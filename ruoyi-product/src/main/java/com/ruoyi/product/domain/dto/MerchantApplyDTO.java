package com.ruoyi.product.domain.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.io.Serializable;
import java.util.List;

/**
 * 商家入驻申请DTO
 *
 * @author liaohui
 * @date 2025-11-18
 */
public class MerchantApplyDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 商家类型: 1-企业, 2-个体
     */
    @NotNull(message = "商家类型不能为空")
    private Integer merchantType;

    /**
     * 联系人
     */
    @NotBlank(message = "联系人不能为空")
    private String contactName;

    /**
     * 联系电话
     */
    @NotBlank(message = "联系电话不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "联系电话格式不正确")
    private String contactMobile;

    /**
     * 联系邮箱
     */
    @Email(message = "邮箱格式不正确")
    private String contactEmail;

    /**
     * 企业名称（企业类型必填）
     */
    private String companyName;

    /**
     * 营业执照号（企业类型必填）
     */
    private String businessLicenseNo;

    /**
     * 法人（企业类型必填）
     */
    private String legalPerson;

    /**
     * 资质列表
     */
    @NotNull(message = "资质信息不能为空")
    @Valid
    private List<MerchantQualificationDTO> qualifications;

    // Getter and Setter methods

    public Integer getMerchantType() {
        return merchantType;
    }

    public void setMerchantType(Integer merchantType) {
        this.merchantType = merchantType;
    }

    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getContactMobile() {
        return contactMobile;
    }

    public void setContactMobile(String contactMobile) {
        this.contactMobile = contactMobile;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getBusinessLicenseNo() {
        return businessLicenseNo;
    }

    public void setBusinessLicenseNo(String businessLicenseNo) {
        this.businessLicenseNo = businessLicenseNo;
    }

    public String getLegalPerson() {
        return legalPerson;
    }

    public void setLegalPerson(String legalPerson) {
        this.legalPerson = legalPerson;
    }

    public List<MerchantQualificationDTO> getQualifications() {
        return qualifications;
    }

    public void setQualifications(List<MerchantQualificationDTO> qualifications) {
        this.qualifications = qualifications;
    }

    @Override
    public String toString() {
        return "MerchantApplyDTO{" +
                "merchantType=" + merchantType +
                ", contactName='" + contactName + '\'' +
                ", contactMobile='" + contactMobile + '\'' +
                ", contactEmail='" + contactEmail + '\'' +
                ", companyName='" + companyName + '\'' +
                ", businessLicenseNo='" + businessLicenseNo + '\'' +
                ", legalPerson='" + legalPerson + '\'' +
                ", qualifications=" + qualifications +
                '}';
    }
}

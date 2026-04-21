package com.ruoyi.product.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 商家入驻申请结果VO
 *
 * @author liaohui
 * @date 2025-11-18
 */
public class MerchantApplyResultVO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 商家ID
     */
    private String merchantId;

    /**
     * 商家编码
     */
    private String merchantCode;

    /**
     * 商家类型: 1-企业, 2-个体
     */
    private Integer merchantType;

    /**
     * 企业名称
     */
    private String companyName;

    /**
     * 联系人
     */
    private String contactName;

    /**
     * 联系电话
     */
    private String contactMobile;

    /**
     * 状态: 0-待审核, 1-正常, 2-已拒绝, 3-已冻结
     */
    private Integer status;

    /**
     * 审核状态: 0-待审核, 1-已通过, 2-已拒绝
     */
    private Integer auditStatus;

    /**
     * 申请时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createdAt;

    // Getter and Setter methods

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public String getMerchantCode() {
        return merchantCode;
    }

    public void setMerchantCode(String merchantCode) {
        this.merchantCode = merchantCode;
    }

    public Integer getMerchantType() {
        return merchantType;
    }

    public void setMerchantType(Integer merchantType) {
        this.merchantType = merchantType;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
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

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(Integer auditStatus) {
        this.auditStatus = auditStatus;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "MerchantApplyResultVO{" +
                "merchantId='" + merchantId + '\'' +
                ", merchantCode='" + merchantCode + '\'' +
                ", merchantType=" + merchantType +
                ", companyName='" + companyName + '\'' +
                ", contactName='" + contactName + '\'' +
                ", contactMobile='" + contactMobile + '\'' +
                ", status=" + status +
                ", auditStatus=" + auditStatus +
                ", createdAt=" + createdAt +
                '}';
    }
}

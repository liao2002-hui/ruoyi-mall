package com.ruoyi.product.domain.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 订单收入记录DTO
 *
 * @author liaohui
 * @date 2025-11-18
 */
public class OrderIncomeDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 商家ID
     */
    @NotBlank(message = "商家ID不能为空")
    private String merchantId;

    /**
     * 订单号
     */
    @NotBlank(message = "订单号不能为空")
    private String orderNo;

    /**
     * 订单金额
     */
    @NotNull(message = "订单金额不能为空")
    @DecimalMin(value = "0.01", message = "订单金额必须大于0")
    private BigDecimal orderAmount;

    /**
     * 佣金金额（平台抽成）
     */
    @NotNull(message = "佣金金额不能为空")
    @DecimalMin(value = "0.00", message = "佣金金额不能为负数")
    private BigDecimal commissionAmount;

    /**
     * 实际到账金额（订单金额 - 佣金）
     */
    @NotNull(message = "实际到账金额不能为空")
    @DecimalMin(value = "0.01", message = "实际到账金额必须大于0")
    private BigDecimal actualAmount;

    /**
     * 备注
     */
    private String remark;

    // Getter and Setter methods

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public BigDecimal getOrderAmount() {
        return orderAmount;
    }

    public void setOrderAmount(BigDecimal orderAmount) {
        this.orderAmount = orderAmount;
    }

    public BigDecimal getCommissionAmount() {
        return commissionAmount;
    }

    public void setCommissionAmount(BigDecimal commissionAmount) {
        this.commissionAmount = commissionAmount;
    }

    public BigDecimal getActualAmount() {
        return actualAmount;
    }

    public void setActualAmount(BigDecimal actualAmount) {
        this.actualAmount = actualAmount;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    @Override
    public String toString() {
        return "OrderIncomeDTO{" +
                "merchantId='" + merchantId + '\'' +
                ", orderNo='" + orderNo + '\'' +
                ", orderAmount=" + orderAmount +
                ", commissionAmount=" + commissionAmount +
                ", actualAmount=" + actualAmount +
                ", remark='" + remark + '\'' +
                '}';
    }
}

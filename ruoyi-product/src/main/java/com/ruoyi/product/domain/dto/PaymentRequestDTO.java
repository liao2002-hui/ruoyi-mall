package com.ruoyi.product.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 支付请求 DTO
 *
 * @author liaohui
 * @since 2025-02-09
 */
public class PaymentRequestDTO {

    /**
     * 订单ID
     */
    @NotNull(message = "订单ID不能为空")
    private Long orderId;

    /**
     * 支付方式（1-余额, 2-微信支付, 3-支付宝）
     */
    @NotNull(message = "支付方式不能为空")
    private Integer paymentMethod;

    /**
     * 客户端类型（用于支付宝）
     * MINI_PROGRAM - 小程序 (alipay.trade.create)
     * H5 - H5网页 (alipay.trade.wap.pay)
     * APP - APP应用 (alipay.trade.app.pay)
     */
    @NotBlank(message = "客户端类型不能为空")
    private String clientType;

    /**
     * 买家支付宝用户ID（小程序支付必填）
     */
    private String buyerId;

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Integer getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(Integer paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getClientType() {
        return clientType;
    }

    public void setClientType(String clientType) {
        this.clientType = clientType;
    }

    public String getBuyerId() {
        return buyerId;
    }

    public void setBuyerId(String buyerId) {
        this.buyerId = buyerId;
    }
}

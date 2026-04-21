package com.ruoyi.product.domain.vo;

import java.math.BigDecimal;

/**
 * 支付参数 VO
 *
 * @author liaohui
 * @since 2025-02-09
 */
public class PaymentParamsVO {

    /**
     * 订单ID
     */
    private Long orderId;

    /**
     * 订单号
     */
    private String orderNo;

    /**
     * 支付流水号
     */
    private String paymentNo;

    /**
     * 支付金额
     */
    private BigDecimal payAmount;

    /**
     * 支付方式（1-余额, 2-微信支付, 3-支付宝）
     */
    private Integer payType;

    /**
     * 支付渠道（对应具体的支付接口）
     */
    private String payChannel;

    /**
     * 客户端类型（MINI_PROGRAM, H5, APP）
     */
    private String clientType;

    /**
     * 支付参数（JSON字符串或HTML表单）
     * - 小程序：JSON字符串（包含 trade_no）
     * - H5：HTML表单字符串
     * - APP：订单信息字符串
     */
    private String paymentParams;

    /**
     * 支付状态（0-待支付, 1-支付成功, 2-支付失败, 3-已关闭）
     */
    private Integer status;

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getPaymentNo() {
        return paymentNo;
    }

    public void setPaymentNo(String paymentNo) {
        this.paymentNo = paymentNo;
    }

    public BigDecimal getPayAmount() {
        return payAmount;
    }

    public void setPayAmount(BigDecimal payAmount) {
        this.payAmount = payAmount;
    }

    public Integer getPayType() {
        return payType;
    }

    public void setPayType(Integer payType) {
        this.payType = payType;
    }

    public String getPayChannel() {
        return payChannel;
    }

    public void setPayChannel(String payChannel) {
        this.payChannel = payChannel;
    }

    public String getClientType() {
        return clientType;
    }

    public void setClientType(String clientType) {
        this.clientType = clientType;
    }

    public String getPaymentParams() {
        return paymentParams;
    }

    public void setPaymentParams(String paymentParams) {
        this.paymentParams = paymentParams;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}

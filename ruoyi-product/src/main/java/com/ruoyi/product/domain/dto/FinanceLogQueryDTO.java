package com.ruoyi.product.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 财务流水查询DTO
 *
 * @author liaohui
 * @date 2025-11-18
 */
public class FinanceLogQueryDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 商家ID
     */
    private String merchantId;

    /**
     * 交易类型: 1-订单收入, 2-提现, 3-退款, 4-佣金扣除, 5-保证金冻结, 6-保证金解冻
     */
    private Integer transactionType;

    /**
     * 开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startTime;

    /**
     * 结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endTime;

    // Getter and Setter methods

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public Integer getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(Integer transactionType) {
        this.transactionType = transactionType;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    @Override
    public String toString() {
        return "FinanceLogQueryDTO{" +
                "merchantId='" + merchantId + '\'' +
                ", transactionType=" + transactionType +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                '}';
    }
}

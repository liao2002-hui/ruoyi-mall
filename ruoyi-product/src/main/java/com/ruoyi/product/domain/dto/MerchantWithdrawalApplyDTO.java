package com.ruoyi.product.domain.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 商家提现申请DTO
 *
 * @author liaohui
 * @date 2025-11-18
 */
public class MerchantWithdrawalApplyDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 提现金额
     */
    @NotNull(message = "提现金额不能为空")
    @DecimalMin(value = "0.01", message = "提现金额必须大于0")
    private BigDecimal amount;

    /**
     * 账户类型: 1-银行卡, 2-支付宝
     */
    @NotNull(message = "账户类型不能为空")
    private Integer accountType;

    /**
     * 账户名
     */
    @NotBlank(message = "账户名不能为空")
    private String accountName;

    /**
     * 账号
     */
    @NotBlank(message = "账号不能为空")
    private String accountNo;

    /**
     * 银行名称（银行卡类型必填）
     */
    private String bankName;

    // Getter and Setter methods

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Integer getAccountType() {
        return accountType;
    }

    public void setAccountType(Integer accountType) {
        this.accountType = accountType;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    @Override
    public String toString() {
        return "MerchantWithdrawalApplyDTO{" +
                "amount=" + amount +
                ", accountType=" + accountType +
                ", accountName='" + accountName + '\'' +
                ", accountNo='" + accountNo + '\'' +
                ", bankName='" + bankName + '\'' +
                '}';
    }
}

package com.ruoyi.product.domain.vo;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 商家财务概况VO
 *
 * @author liaohui
 * @date 2025-11-18
 */
public class MerchantFinanceOverviewVO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 商家ID
     */
    private String merchantId;

    /**
     * 可用余额
     */
    private BigDecimal balance;

    /**
     * 冻结余额
     */
    private BigDecimal frozenBalance;

    /**
     * 累计收入
     */
    private BigDecimal totalIncome;

    /**
     * 累计提现
     */
    private BigDecimal totalWithdraw;

    /**
     * 累计佣金
     */
    private BigDecimal totalCommission;

    /**
     * 保证金金额
     */
    private BigDecimal depositAmount;

    /**
     * 保证金可用金额
     */
    private BigDecimal depositAvailableAmount;

    /**
     * 待审核提现金额
     */
    private BigDecimal pendingWithdrawal;

    // Getter and Setter methods

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public BigDecimal getFrozenBalance() {
        return frozenBalance;
    }

    public void setFrozenBalance(BigDecimal frozenBalance) {
        this.frozenBalance = frozenBalance;
    }

    public BigDecimal getTotalIncome() {
        return totalIncome;
    }

    public void setTotalIncome(BigDecimal totalIncome) {
        this.totalIncome = totalIncome;
    }

    public BigDecimal getTotalWithdraw() {
        return totalWithdraw;
    }

    public void setTotalWithdraw(BigDecimal totalWithdraw) {
        this.totalWithdraw = totalWithdraw;
    }

    public BigDecimal getTotalCommission() {
        return totalCommission;
    }

    public void setTotalCommission(BigDecimal totalCommission) {
        this.totalCommission = totalCommission;
    }

    public BigDecimal getDepositAmount() {
        return depositAmount;
    }

    public void setDepositAmount(BigDecimal depositAmount) {
        this.depositAmount = depositAmount;
    }

    public BigDecimal getDepositAvailableAmount() {
        return depositAvailableAmount;
    }

    public void setDepositAvailableAmount(BigDecimal depositAvailableAmount) {
        this.depositAvailableAmount = depositAvailableAmount;
    }

    public BigDecimal getPendingWithdrawal() {
        return pendingWithdrawal;
    }

    public void setPendingWithdrawal(BigDecimal pendingWithdrawal) {
        this.pendingWithdrawal = pendingWithdrawal;
    }

    @Override
    public String toString() {
        return "MerchantFinanceOverviewVO{" +
                "merchantId='" + merchantId + '\'' +
                ", balance=" + balance +
                ", frozenBalance=" + frozenBalance +
                ", totalIncome=" + totalIncome +
                ", totalWithdraw=" + totalWithdraw +
                ", totalCommission=" + totalCommission +
                ", depositAmount=" + depositAmount +
                ", depositAvailableAmount=" + depositAvailableAmount +
                ", pendingWithdrawal=" + pendingWithdrawal +
                '}';
    }
}

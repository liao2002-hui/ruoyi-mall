package com.ruoyi.product.domain.vo;

import java.math.BigDecimal;

/**
 * SKU选择器项VO
 *
 * @author liaohui
 * @date 2025-11-17
 */
public class SkuSelectorItemVO {

    /**
     * SKU ID
     */
    private String id;

    /**
     * SKU编码
     */
    private String skuCode;

    /**
     * SKU图片
     */
    private String skuImage;

    /**
     * 价格（元）
     */
    private BigDecimal price;

    /**
     * 库存
     */
    private Long stock;

    /**
     * 规格值JSON字符串
     * 格式: {"容量":"256GB","颜色":"深空黑色"}
     */
    private String specValues;

    /**
     * 状态: 0-禁用, 1-正常
     */
    private Long status;

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSkuCode() {
        return skuCode;
    }

    public void setSkuCode(String skuCode) {
        this.skuCode = skuCode;
    }

    public String getSkuImage() {
        return skuImage;
    }

    public void setSkuImage(String skuImage) {
        this.skuImage = skuImage;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Long getStock() {
        return stock;
    }

    public void setStock(Long stock) {
        this.stock = stock;
    }

    public String getSpecValues() {
        return specValues;
    }

    public void setSpecValues(String specValues) {
        this.specValues = specValues;
    }

    public Long getStatus() {
        return status;
    }

    public void setStatus(Long status) {
        this.status = status;
    }
}

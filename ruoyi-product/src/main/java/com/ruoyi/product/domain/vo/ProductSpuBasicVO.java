package com.ruoyi.product.domain.vo;

/**
 * 商品SPU基本信息VO（用于SKU选择器）
 *
 * @author liaohui
 * @date 2025-11-17
 */
public class ProductSpuBasicVO {

    /**
     * 商品ID
     */
    private String id;

    /**
     * 商品名称
     */
    private String productName;

    /**
     * 商品主图
     */
    private String mainImage;

    /**
     * 状态: 0-仓库中, 1-已上架, 2-已下架
     */
    private Long status;

    /**
     * 审核状态: 0-待审核, 1-已通过, 2-已拒绝
     */
    private Long auditStatus;

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getMainImage() {
        return mainImage;
    }

    public void setMainImage(String mainImage) {
        this.mainImage = mainImage;
    }

    public Long getStatus() {
        return status;
    }

    public void setStatus(Long status) {
        this.status = status;
    }

    public Long getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(Long auditStatus) {
        this.auditStatus = auditStatus;
    }
}

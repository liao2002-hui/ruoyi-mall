package com.ruoyi.product.domain.dto;

import java.math.BigDecimal;

/**
 * 商品列表查询参数DTO（移动端共享）
 *
 * @author liaohui
 * @date 2025-01-17
 */
public class ProductListQueryDTO
{
    /**
     * 分类ID
     */
    private String categoryId;

    /**
     * 品牌ID
     */
    private Long brandId;

    /**
     * 搜索关键词（商品名称或关键词）
     */
    private String keyword;

    /**
     * 最低价格
     */
    private BigDecimal minPrice;

    /**
     * 最高价格
     */
    private BigDecimal maxPrice;

    /**
     * 排序方式
     * - comprehensive: 综合排序（默认）
     * - sales: 销量排序
     * - price_asc: 价格升序
     * - price_desc: 价格降序
     * - new: 新品排序
     */
    private String sortBy;

    /**
     * 是否仅显示新品
     */
    private Boolean isNew;

    /**
     * 是否仅显示热卖商品
     */
    private Boolean isHot;

    /**
     * 是否仅显示包邮商品
     */
    private Boolean isFreeShipping;

    public String getCategoryId()
    {
        return categoryId;
    }

    public void setCategoryId(String categoryId)
    {
        this.categoryId = categoryId;
    }

    public Long getBrandId()
    {
        return brandId;
    }

    public void setBrandId(Long brandId)
    {
        this.brandId = brandId;
    }

    public String getKeyword()
    {
        return keyword;
    }

    public void setKeyword(String keyword)
    {
        this.keyword = keyword;
    }

    public BigDecimal getMinPrice()
    {
        return minPrice;
    }

    public void setMinPrice(BigDecimal minPrice)
    {
        this.minPrice = minPrice;
    }

    public BigDecimal getMaxPrice()
    {
        return maxPrice;
    }

    public void setMaxPrice(BigDecimal maxPrice)
    {
        this.maxPrice = maxPrice;
    }

    public String getSortBy()
    {
        return sortBy;
    }

    public void setSortBy(String sortBy)
    {
        this.sortBy = sortBy;
    }

    public Boolean getIsNew()
    {
        return isNew;
    }

    public void setIsNew(Boolean isNew)
    {
        this.isNew = isNew;
    }

    public Boolean getIsHot()
    {
        return isHot;
    }

    public void setIsHot(Boolean isHot)
    {
        this.isHot = isHot;
    }

    public Boolean getIsFreeShipping()
    {
        return isFreeShipping;
    }

    public void setIsFreeShipping(Boolean isFreeShipping)
    {
        this.isFreeShipping = isFreeShipping;
    }

    @Override
    public String toString()
    {
        return "ProductListQueryDTO{" +
                "categoryId='" + categoryId + '\'' +
                ", brandId=" + brandId +
                ", keyword='" + keyword + '\'' +
                ", minPrice=" + minPrice +
                ", maxPrice=" + maxPrice +
                ", sortBy='" + sortBy + '\'' +
                ", isNew=" + isNew +
                ", isHot=" + isHot +
                ", isFreeShipping=" + isFreeShipping +
                '}';
    }
}

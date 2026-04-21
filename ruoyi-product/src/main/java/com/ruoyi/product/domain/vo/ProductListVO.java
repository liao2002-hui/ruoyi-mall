package com.ruoyi.product.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 商品列表响应VO（移动端共享）
 *
 * @author liaohui
 * @date 2025-01-17
 */
public class ProductListVO
{
    /**
     * SPU ID
     */
    private String id;

    /**
     * 商品名称
     */
    private String productName;

    /**
     * 副标题
     */
    private String subTitle;

    /**
     * 主图URL
     */
    private String mainImage;

    /**
     * 最低价格（SKU最低价）
     */
    private BigDecimal minPrice;

    /**
     * 最高价格（SKU最高价）
     */
    private BigDecimal maxPrice;

    /**
     * 总销量（实际销量 + 虚拟销量）
     */
    private Long totalSales;

    /**
     * 浏览量
     */
    private Long viewCount;

    /**
     * 收藏量
     */
    private Long favoriteCount;

    /**
     * 评论数
     */
    private Long commentCount;

    /**
     * 好评率
     */
    private BigDecimal goodCommentRate;

    /**
     * 是否新品
     */
    private Boolean isNew;

    /**
     * 是否热卖
     */
    private Boolean isHot;

    /**
     * 是否推荐
     */
    private Boolean isRecommend;

    /**
     * 是否包邮
     */
    private Boolean isFreeShipping;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createdAt;

    public String getId()
    {
        return id;
    }

    public void setId(String id)
    {
        this.id = id;
    }

    public String getProductName()
    {
        return productName;
    }

    public void setProductName(String productName)
    {
        this.productName = productName;
    }

    public String getSubTitle()
    {
        return subTitle;
    }

    public void setSubTitle(String subTitle)
    {
        this.subTitle = subTitle;
    }

    public String getMainImage()
    {
        return mainImage;
    }

    public void setMainImage(String mainImage)
    {
        this.mainImage = mainImage;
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

    public Long getTotalSales()
    {
        return totalSales;
    }

    public void setTotalSales(Long totalSales)
    {
        this.totalSales = totalSales;
    }

    public Long getViewCount()
    {
        return viewCount;
    }

    public void setViewCount(Long viewCount)
    {
        this.viewCount = viewCount;
    }

    public Long getFavoriteCount()
    {
        return favoriteCount;
    }

    public void setFavoriteCount(Long favoriteCount)
    {
        this.favoriteCount = favoriteCount;
    }

    public Long getCommentCount()
    {
        return commentCount;
    }

    public void setCommentCount(Long commentCount)
    {
        this.commentCount = commentCount;
    }

    public BigDecimal getGoodCommentRate()
    {
        return goodCommentRate;
    }

    public void setGoodCommentRate(BigDecimal goodCommentRate)
    {
        this.goodCommentRate = goodCommentRate;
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

    public Boolean getIsRecommend()
    {
        return isRecommend;
    }

    public void setIsRecommend(Boolean isRecommend)
    {
        this.isRecommend = isRecommend;
    }

    public Boolean getIsFreeShipping()
    {
        return isFreeShipping;
    }

    public void setIsFreeShipping(Boolean isFreeShipping)
    {
        this.isFreeShipping = isFreeShipping;
    }

    public Date getCreatedAt()
    {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt)
    {
        this.createdAt = createdAt;
    }

    @Override
    public String toString()
    {
        return "ProductListVO{" +
                "id='" + id + '\'' +
                ", productName='" + productName + '\'' +
                ", subTitle='" + subTitle + '\'' +
                ", mainImage='" + mainImage + '\'' +
                ", minPrice=" + minPrice +
                ", maxPrice=" + maxPrice +
                ", totalSales=" + totalSales +
                ", viewCount=" + viewCount +
                ", favoriteCount=" + favoriteCount +
                ", commentCount=" + commentCount +
                ", goodCommentRate=" + goodCommentRate +
                ", isNew=" + isNew +
                ", isHot=" + isHot +
                ", isRecommend=" + isRecommend +
                ", isFreeShipping=" + isFreeShipping +
                ", createdAt=" + createdAt +
                '}';
    }
}

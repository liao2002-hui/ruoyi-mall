package com.ruoyi.product.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 移动端商品详情响应VO（移动端共享）
 *
 * @author liaohui
 * @date 2025-01-17
 */
public class MobileProductDetailVO
{
    /**
     * SPU ID
     */
    private String id;

    /**
     * SPU编码
     */
    private String spuCode;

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
     * 视频URL
     */
    private String videoUrl;

    /**
     * 商品详情（富文本）
     */
    private String description;

    /**
     * 关键词
     */
    private String keywords;

    /**
     * 单位
     */
    private String unit;

    /**
     * 重量(kg)
     */
    private BigDecimal weight;

    /**
     * 体积(m³)
     */
    private BigDecimal volume;

    /**
     * 是否包邮
     */
    private Boolean isFreeShipping;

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
     * 品牌ID
     */
    private String brandId;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 品牌Logo
     */
    private String brandLogo;

    /**
     * 分类ID
     */
    private String categoryId;

    /**
     * 分类名称
     */
    private String categoryName;

    /**
     * SKU列表
     */
    private List<SkuVO> skuList;

    /**
     * 商品图片列表
     */
    private List<ProductImageVO> images;

    /**
     * 商品参数列表
     */
    private List<ProductParamVO> params;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createdAt;

    // Getters and Setters

    public String getId()
    {
        return id;
    }

    public void setId(String id)
    {
        this.id = id;
    }

    public String getSpuCode()
    {
        return spuCode;
    }

    public void setSpuCode(String spuCode)
    {
        this.spuCode = spuCode;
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

    public String getVideoUrl()
    {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl)
    {
        this.videoUrl = videoUrl;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public String getKeywords()
    {
        return keywords;
    }

    public void setKeywords(String keywords)
    {
        this.keywords = keywords;
    }

    public String getUnit()
    {
        return unit;
    }

    public void setUnit(String unit)
    {
        this.unit = unit;
    }

    public BigDecimal getWeight()
    {
        return weight;
    }

    public void setWeight(BigDecimal weight)
    {
        this.weight = weight;
    }

    public BigDecimal getVolume()
    {
        return volume;
    }

    public void setVolume(BigDecimal volume)
    {
        this.volume = volume;
    }

    public Boolean getIsFreeShipping()
    {
        return isFreeShipping;
    }

    public void setIsFreeShipping(Boolean isFreeShipping)
    {
        this.isFreeShipping = isFreeShipping;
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

    public String getBrandId()
    {
        return brandId;
    }

    public void setBrandId(String brandId)
    {
        this.brandId = brandId;
    }

    public String getBrandName()
    {
        return brandName;
    }

    public void setBrandName(String brandName)
    {
        this.brandName = brandName;
    }

    public String getBrandLogo()
    {
        return brandLogo;
    }

    public void setBrandLogo(String brandLogo)
    {
        this.brandLogo = brandLogo;
    }

    public String getCategoryId()
    {
        return categoryId;
    }

    public void setCategoryId(String categoryId)
    {
        this.categoryId = categoryId;
    }

    public String getCategoryName()
    {
        return categoryName;
    }

    public void setCategoryName(String categoryName)
    {
        this.categoryName = categoryName;
    }

    public List<SkuVO> getSkuList()
    {
        return skuList;
    }

    public void setSkuList(List<SkuVO> skuList)
    {
        this.skuList = skuList;
    }

    public List<ProductImageVO> getImages()
    {
        return images;
    }

    public void setImages(List<ProductImageVO> images)
    {
        this.images = images;
    }

    public List<ProductParamVO> getParams()
    {
        return params;
    }

    public void setParams(List<ProductParamVO> params)
    {
        this.params = params;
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
        return "MobileProductDetailVO{" +
                "id='" + id + '\'' +
                ", spuCode='" + spuCode + '\'' +
                ", productName='" + productName + '\'' +
                ", subTitle='" + subTitle + '\'' +
                ", mainImage='" + mainImage + '\'' +
                ", videoUrl='" + videoUrl + '\'' +
                ", description='" + description + '\'' +
                ", keywords='" + keywords + '\'' +
                ", unit='" + unit + '\'' +
                ", weight=" + weight +
                ", volume=" + volume +
                ", isFreeShipping=" + isFreeShipping +
                ", totalSales=" + totalSales +
                ", viewCount=" + viewCount +
                ", favoriteCount=" + favoriteCount +
                ", commentCount=" + commentCount +
                ", goodCommentRate=" + goodCommentRate +
                ", isNew=" + isNew +
                ", isHot=" + isHot +
                ", isRecommend=" + isRecommend +
                ", brandId='" + brandId + '\'' +
                ", brandName='" + brandName + '\'' +
                ", brandLogo='" + brandLogo + '\'' +
                ", categoryId='" + categoryId + '\'' +
                ", categoryName='" + categoryName + '\'' +
                ", skuList=" + skuList +
                ", images=" + images +
                ", params=" + params +
                ", createdAt=" + createdAt +
                '}';
    }
}

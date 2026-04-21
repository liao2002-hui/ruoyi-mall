package com.ruoyi.product.domain.vo;

/**
 * 商品图片VO（移动端共享）
 *
 * @author liaohui
 * @date 2025-01-17
 */
public class ProductImageVO
{
    /**
     * 图片ID
     */
    private String id;

    /**
     * 图片URL
     */
    private String imageUrl;

    /**
     * 图片类型: 1-主图, 2-详情图
     */
    private Integer imageType;

    /**
     * 排序
     */
    private Long sortOrder;

    // Getters and Setters

    public String getId()
    {
        return id;
    }

    public void setId(String id)
    {
        this.id = id;
    }

    public String getImageUrl()
    {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl)
    {
        this.imageUrl = imageUrl;
    }

    public Integer getImageType()
    {
        return imageType;
    }

    public void setImageType(Integer imageType)
    {
        this.imageType = imageType;
    }

    public Long getSortOrder()
    {
        return sortOrder;
    }

    public void setSortOrder(Long sortOrder)
    {
        this.sortOrder = sortOrder;
    }

    @Override
    public String toString()
    {
        return "ProductImageVO{" +
                "id='" + id + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                ", imageType=" + imageType +
                ", sortOrder=" + sortOrder +
                '}';
    }
}

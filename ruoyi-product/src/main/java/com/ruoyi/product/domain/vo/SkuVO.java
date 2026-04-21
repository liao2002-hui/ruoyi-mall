package com.ruoyi.product.domain.vo;

import java.math.BigDecimal;

/**
 * SKU信息VO（移动端共享）
 *
 * @author liaohui
 * @date 2025-01-17
 */
public class SkuVO
{
    /**
     * SKU ID
     */
    private String id;

    /**
     * SKU编码
     */
    private String skuCode;

    /**
     * SKU名称
     */
    private String skuName;

    /**
     * 规格值JSON: {"颜色":"红色","尺寸":"XL"}
     */
    private String specValues;

    /**
     * 售价
     */
    private BigDecimal price;

    /**
     * 市场价
     */
    private BigDecimal marketPrice;

    /**
     * 库存
     */
    private Long stock;

    /**
     * SKU图片
     */
    private String skuImage;

    /**
     * 条形码
     */
    private String barcode;

    /**
     * 重量(kg)
     */
    private BigDecimal weight;

    /**
     * 体积(m³)
     */
    private BigDecimal volume;

    // Getters and Setters

    public String getId()
    {
        return id;
    }

    public void setId(String id)
    {
        this.id = id;
    }

    public String getSkuCode()
    {
        return skuCode;
    }

    public void setSkuCode(String skuCode)
    {
        this.skuCode = skuCode;
    }

    public String getSkuName()
    {
        return skuName;
    }

    public void setSkuName(String skuName)
    {
        this.skuName = skuName;
    }

    public String getSpecValues()
    {
        return specValues;
    }

    public void setSpecValues(String specValues)
    {
        this.specValues = specValues;
    }

    public BigDecimal getPrice()
    {
        return price;
    }

    public void setPrice(BigDecimal price)
    {
        this.price = price;
    }

    public BigDecimal getMarketPrice()
    {
        return marketPrice;
    }

    public void setMarketPrice(BigDecimal marketPrice)
    {
        this.marketPrice = marketPrice;
    }

    public Long getStock()
    {
        return stock;
    }

    public void setStock(Long stock)
    {
        this.stock = stock;
    }

    public String getSkuImage()
    {
        return skuImage;
    }

    public void setSkuImage(String skuImage)
    {
        this.skuImage = skuImage;
    }

    public String getBarcode()
    {
        return barcode;
    }

    public void setBarcode(String barcode)
    {
        this.barcode = barcode;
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

    @Override
    public String toString()
    {
        return "SkuVO{" +
                "id='" + id + '\'' +
                ", skuCode='" + skuCode + '\'' +
                ", skuName='" + skuName + '\'' +
                ", specValues='" + specValues + '\'' +
                ", price=" + price +
                ", marketPrice=" + marketPrice +
                ", stock=" + stock +
                ", skuImage='" + skuImage + '\'' +
                ", barcode='" + barcode + '\'' +
                ", weight=" + weight +
                ", volume=" + volume +
                '}';
    }
}

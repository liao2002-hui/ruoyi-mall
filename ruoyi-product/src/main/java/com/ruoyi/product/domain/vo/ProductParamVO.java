package com.ruoyi.product.domain.vo;

/**
 * 商品参数VO（移动端共享）
 *
 * @author liaohui
 * @date 2025-01-17
 */
public class ProductParamVO
{
    /**
     * 参数ID
     */
    private String id;

    /**
     * 参数名
     */
    private String paramName;

    /**
     * 参数值
     */
    private String paramValue;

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

    public String getParamName()
    {
        return paramName;
    }

    public void setParamName(String paramName)
    {
        this.paramName = paramName;
    }

    public String getParamValue()
    {
        return paramValue;
    }

    public void setParamValue(String paramValue)
    {
        this.paramValue = paramValue;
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
        return "ProductParamVO{" +
                "id='" + id + '\'' +
                ", paramName='" + paramName + '\'' +
                ", paramValue='" + paramValue + '\'' +
                ", sortOrder=" + sortOrder +
                '}';
    }
}

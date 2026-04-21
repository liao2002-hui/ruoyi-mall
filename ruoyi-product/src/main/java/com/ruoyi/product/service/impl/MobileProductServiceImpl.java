package com.ruoyi.product.service.impl;


import com.ruoyi.product.domain.dto.ProductListQueryDTO;
import com.ruoyi.product.domain.vo.*;
import com.ruoyi.product.mapper.MobileProductMapper;
import com.ruoyi.product.service.IMobileProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 移动端商品Service实现
 *
 * @author liaohui
 * @date 2025-01-17
 */
@Service
public class MobileProductServiceImpl implements IMobileProductService
{
    @Autowired
    private MobileProductMapper mobileProductMapper;

    /**
     * 查询移动端商品列表
     * 只返回已上架且审核通过的商品（status=1, audit_status=1, deleted_at IS NULL）
     *
     * @param queryDTO 查询参数
     * @return 商品列表VO集合
     */
    @Override
    public List<ProductListVO> selectProductList(ProductListQueryDTO queryDTO)
    {
        return mobileProductMapper.selectMobileProductList(queryDTO);
    }

    /**
     * 查询移动端商品详情
     * 包含基本信息、SKU列表、图片列表、参数列表
     *
     * @param spuId SPU ID
     * @return 商品详情VO
     */
    @Override
    public MobileProductDetailVO selectProductDetail(String spuId)
    {
        // 1. 查询商品基本信息
        MobileProductDetailVO productDetail = mobileProductMapper.selectMobileProductDetail(spuId);

        if (productDetail == null)
        {
            return null;
        }

        // 2. 查询SKU列表
        List<SkuVO> skuList = mobileProductMapper.selectProductSkuList(spuId);
        productDetail.setSkuList(skuList);

        // 3. 查询图片列表
        List<ProductImageVO> images = mobileProductMapper.selectProductImages(spuId);
        productDetail.setImages(images);

        // 4. 查询参数列表
        List<ProductParamVO> params = mobileProductMapper.selectProductParams(spuId);
        productDetail.setParams(params);

        return productDetail;
    }
}

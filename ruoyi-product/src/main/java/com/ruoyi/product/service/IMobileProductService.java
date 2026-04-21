package com.ruoyi.product.service;



import com.ruoyi.product.domain.dto.ProductListQueryDTO;
import com.ruoyi.product.domain.vo.MobileProductDetailVO;
import com.ruoyi.product.domain.vo.ProductListVO;

import java.util.List;

/**
 * 移动端商品Service接口
 *
 * @author liaohui
 * @date 2025-01-17
 */
public interface IMobileProductService
{
    /**
     * 查询移动端商品列表
     * 只返回已上架且审核通过的商品（status=1, audit_status=1, deleted_at IS NULL）
     *
     * @param queryDTO 查询参数
     * @return 商品列表VO集合
     */
    List<ProductListVO> selectProductList(ProductListQueryDTO queryDTO);

    /**
     * 查询移动端商品详情
     * 包含基本信息、SKU列表、图片列表、参数列表
     *
     * @param spuId SPU ID
     * @return 商品详情VO
     */
    MobileProductDetailVO selectProductDetail(String spuId);
}

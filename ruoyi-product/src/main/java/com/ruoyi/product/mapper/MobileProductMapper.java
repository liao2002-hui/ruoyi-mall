package com.ruoyi.product.mapper;



import com.ruoyi.product.domain.dto.ProductListQueryDTO;
import com.ruoyi.product.domain.vo.*;

import java.util.List;

/**
 * 移动端商品 Mapper接口（共享）
 *
 * 说明：此接口放在mall-system模块中，供mall-mobile模块使用
 * 与mall-admin中的ProductSpuMapper分离，避免Bean命名冲突
 *
 * @author liaohui
 * @date 2025-01-17
 */
public interface MobileProductMapper
{
    /**
     * 移动端商品列表查询（包含SKU价格区间）
     * 查询条件：status=1（已上架）, audit_status=1（已通过审核）, deleted_at IS NULL
     *
     * @param queryDTO 查询参数
     * @return 商品列表VO集合
     */
    List<ProductListVO> selectMobileProductList(ProductListQueryDTO queryDTO);

    /**
     * 查询移动端商品详情（基本信息）
     * 查询条件：status=1（已上架）, audit_status=1（已通过审核）, deleted_at IS NULL
     *
     * @param spuId SPU ID
     * @return 商品详情VO
     */
    MobileProductDetailVO selectMobileProductDetail(String spuId);

    /**
     * 查询商品SKU列表
     *
     * @param spuId SPU ID
     * @return SKU列表
     */
    List<SkuVO> selectProductSkuList(String spuId);

    /**
     * 查询商品图片列表
     *
     * @param spuId SPU ID
     * @return 图片列表
     */
    List<ProductImageVO> selectProductImages(String spuId);

    /**
     * 查询商品参数列表
     *
     * @param spuId SPU ID
     * @return 参数列表
     */
    List<ProductParamVO> selectProductParams(String spuId);

    /**
     * 查询商品基本信息（用于SKU选择器）
     * 查询条件：status=1（已上架）, audit_status=1（已通过审核）, deleted_at IS NULL
     *
     * @param spuId SPU ID
     * @return 商品基本信息
     */
    ProductSpuBasicVO selectProductSpuBasic(String spuId);

    /**
     * 查询商品SKU列表（用于SKU选择器，包含规格值）
     * 查询条件：status=1（正常）, deleted_at IS NULL
     *
     * @param spuId SPU ID
     * @return SKU列表（包含规格值）
     */
    List<SkuSelectorItemVO> selectSkuSelectorItems(String spuId);
}

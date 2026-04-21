package com.ruoyi.product.service;


import com.ruoyi.product.domain.vo.SkuSelectorVO;

/**
 * Mobile Product SKU Selector Service
 *
 * @author liaohui
 * @date 2025-11-17
 */
public interface IMobileProductSkuService {

    /**
     * Get SKU selector data for vk-data-goods-sku-popup plugin
     *
     * @param spuId Product SPU ID
     * @return SKU selector data in plugin-required format
     */
    SkuSelectorVO getSkuSelectorData(String spuId);
}

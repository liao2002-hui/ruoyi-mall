package com.ruoyi.product.service.impl;

import com.alibaba.fastjson2.JSONObject;

import com.ruoyi.common.core.exception.ServiceException;
import com.ruoyi.product.domain.vo.ProductSpuBasicVO;
import com.ruoyi.product.domain.vo.SkuSelectorItemVO;
import com.ruoyi.product.domain.vo.SkuSelectorVO;
import com.ruoyi.product.mapper.MobileProductMapper;
import com.ruoyi.product.service.IMobileProductSkuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Mobile Product SKU Selector Service Implementation
 *
 * @author liaohui
 * @date 2025-11-17
 */
@Service
public class MobileProductSkuServiceImpl implements IMobileProductSkuService {

    @Autowired
    private MobileProductMapper mobileProductMapper;

    @Override
    public SkuSelectorVO getSkuSelectorData(String spuId) {
        // 1. Get SPU basic info
        ProductSpuBasicVO spu = mobileProductMapper.selectProductSpuBasic(spuId);
        if (spu == null) {
            throw new ServiceException("商品不存在");
        }

        // Only return published and approved products
        if (spu.getStatus() != 1 || spu.getAuditStatus() != 1) {
            throw new ServiceException("商品未上架或未通过审核");
        }

        // 2. Get all SKUs for this SPU
        List<SkuSelectorItemVO> skuList = mobileProductMapper.selectSkuSelectorItems(spuId);
        if (skuList == null || skuList.isEmpty()) {
            throw new ServiceException("商品SKU不存在");
        }

        // Filter only active SKUs
        skuList = skuList.stream()
                .filter(sku -> sku.getStatus() == 1)
                .collect(Collectors.toList());

        if (skuList.isEmpty()) {
            throw new ServiceException("商品无可用SKU");
        }

        // 3. Parse spec values and build spec_list
        // Use LinkedHashMap to preserve order (important: sku_name_arr order must match spec_list order)
        Map<String, LinkedHashSet<String>> specMap = new LinkedHashMap<>();

        for (SkuSelectorItemVO sku : skuList) {
            String specValuesJson = sku.getSpecValues();
            if (specValuesJson != null && !specValuesJson.isEmpty()) {
                try {
                    JSONObject specObj = JSONObject.parseObject(specValuesJson);
                    // Preserve insertion order
                    for (String specName : specObj.keySet()) {
                        specMap.computeIfAbsent(specName, k -> new LinkedHashSet<>())
                                .add(specObj.getString(specName));
                    }
                } catch (Exception e) {
                    throw new ServiceException("SKU规格数据格式错误: " + sku.getId());
                }
            }
        }

        // Handle products with no specs (single SKU products)
        if (specMap.isEmpty()) {
            return buildSingleSkuData(spu, skuList.get(0));
        }

        // 4. Build spec_list
        List<SkuSelectorVO.SpecItem> specList = new ArrayList<>();
        for (Map.Entry<String, LinkedHashSet<String>> entry : specMap.entrySet()) {
            String specName = entry.getKey();
            SkuSelectorVO.SpecItem specItem = new SkuSelectorVO.SpecItem();
            specItem.setName(specName);

            List<SkuSelectorVO.SpecValue> specValues = entry.getValue().stream()
                    .map(valueName -> {
                        SkuSelectorVO.SpecValue value = new SkuSelectorVO.SpecValue();
                        value.setName(valueName);
                        return value;
                    })
                    .collect(Collectors.toList());

            specItem.setList(specValues);
            specList.add(specItem);
        }

        // 5. Build sku_list
        List<String> specNameOrder = new ArrayList<>(specMap.keySet());

        List<SkuSelectorVO.SkuItem> skuItems = skuList.stream()
                .map(sku -> {
                    SkuSelectorVO.SkuItem item = new SkuSelectorVO.SkuItem();
                    item.set_id(sku.getId());
                    item.setGoods_id(spu.getId());
                    item.setGoods_name(spu.getProductName());
                    item.setImage(sku.getSkuImage() != null ? sku.getSkuImage() : spu.getMainImage());

                    // Convert price from yuan (BigDecimal) to fen (Long)
                    // Database: 99.99 yuan → Plugin: 9999 fen
                    if (sku.getPrice() != null) {
                        item.setPrice(sku.getPrice().multiply(new BigDecimal(100)).longValue());
                    } else {
                        item.setPrice(0L);
                    }

                    item.setStock(sku.getStock() != null ? sku.getStock() : 0L);

                    // Build sku_name_arr in the same order as spec_list
                    List<String> skuNameArr = new ArrayList<>();
                    String specValuesJson = sku.getSpecValues();
                    if (specValuesJson != null && !specValuesJson.isEmpty()) {
                        try {
                            JSONObject specObj = JSONObject.parseObject(specValuesJson);
                            for (String specName : specNameOrder) {
                                String valueName = specObj.getString(specName);
                                if (valueName != null) {
                                    skuNameArr.add(valueName);
                                }
                            }
                        } catch (Exception e) {
                            throw new ServiceException("SKU规格数据解析失败: " + sku.getId());
                        }
                    }
                    item.setSku_name_arr(skuNameArr);

                    return item;
                })
                .collect(Collectors.toList());

        // 6. Build result VO
        SkuSelectorVO result = new SkuSelectorVO();
        result.set_id(spu.getId());
        result.setName(spu.getProductName());
        result.setGoods_thumb(spu.getMainImage());
        result.setSku_list(skuItems);
        result.setSpec_list(specList);

        return result;
    }

    /**
     * Build SKU selector data for single-SKU products (no specs)
     *
     * @param spu Product SPU basic info
     * @param sku Single SKU
     * @return SKU selector data with default spec
     */
    private SkuSelectorVO buildSingleSkuData(ProductSpuBasicVO spu, SkuSelectorItemVO sku) {
        SkuSelectorVO result = new SkuSelectorVO();
        result.set_id(spu.getId());
        result.setName(spu.getProductName());
        result.setGoods_thumb(spu.getMainImage());

        // Build single SKU item
        SkuSelectorVO.SkuItem skuItem = new SkuSelectorVO.SkuItem();
        skuItem.set_id(sku.getId());
        skuItem.setGoods_id(spu.getId());
        skuItem.setGoods_name(spu.getProductName());
        skuItem.setImage(sku.getSkuImage() != null ? sku.getSkuImage() : spu.getMainImage());

        // Convert price to fen
        if (sku.getPrice() != null) {
            skuItem.setPrice(sku.getPrice().multiply(new BigDecimal(100)).longValue());
        } else {
            skuItem.setPrice(0L);
        }

        skuItem.setStock(sku.getStock() != null ? sku.getStock() : 0L);
        skuItem.setSku_name_arr(Collections.singletonList("默认"));

        result.setSku_list(Collections.singletonList(skuItem));

        // Build default spec
        SkuSelectorVO.SpecValue defaultValue = new SkuSelectorVO.SpecValue();
        defaultValue.setName("默认");

        SkuSelectorVO.SpecItem defaultSpec = new SkuSelectorVO.SpecItem();
        defaultSpec.setName("默认");
        defaultSpec.setList(Collections.singletonList(defaultValue));

        result.setSpec_list(Collections.singletonList(defaultSpec));

        return result;
    }
}

package com.ruoyi.product.controller;


import com.ruoyi.common.core.web.controller.BaseController;
import com.ruoyi.common.core.web.domain.AjaxResult;
import com.ruoyi.common.core.web.page.TableDataInfo;
import com.ruoyi.product.domain.dto.ProductListQueryDTO;
import com.ruoyi.product.domain.vo.MobileProductDetailVO;
import com.ruoyi.product.domain.vo.ProductListVO;
import com.ruoyi.product.domain.vo.SkuSelectorVO;
import com.ruoyi.product.service.IMobileProductService;
import com.ruoyi.product.service.IMobileProductSkuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * 移动端商品Controller
 *
 * 功能：商品浏览、分类浏览、品牌展示、商品搜索
 * API路径：/mobile/product/**
 *
 * @author liao
 * @date 2025-11-12
 */
@RestController
@RequestMapping("/product")
public class ProductController extends BaseController
{
    @Autowired
    private IMobileProductService mobileProductService;

    @Autowired
    private IMobileProductSkuService mobileProductSkuService;

    /**
     * 获取商品列表（分页）
     * 支持分类、品牌、关键词、价格区间筛选，以及多种排序方式
     *
     * @param categoryId 分类ID（可选）
     * @param brandId 品牌ID（可选）
     * @param keyword 搜索关键词（可选）
     * @param minPrice 最低价格（可选）
     * @param maxPrice 最高价格（可选）
     * @param sortBy 排序方式：comprehensive(综合), sales(销量), price_asc(价格升序), price_desc(价格降序), new(新品)
     * @param isNew 是否仅显示新品（可选）
     * @param isHot 是否仅显示热卖（可选）
     * @param isFreeShipping 是否仅显示包邮（可选）
     * @return 商品列表（分页）
     */
    @GetMapping("/list")
    public TableDataInfo list(
            @RequestParam(required = false) String categoryId,
            @RequestParam(required = false) Long brandId,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false, defaultValue = "comprehensive") String sortBy,
            @RequestParam(required = false) Boolean isNew,
            @RequestParam(required = false) Boolean isHot,
            @RequestParam(required = false) Boolean isFreeShipping)
    {
        // 构建查询参数DTO
        ProductListQueryDTO queryDTO = new ProductListQueryDTO();
        queryDTO.setCategoryId(categoryId);
        queryDTO.setBrandId(brandId);
        queryDTO.setKeyword(keyword);
        queryDTO.setMinPrice(minPrice);
        queryDTO.setMaxPrice(maxPrice);
        queryDTO.setSortBy(sortBy);
        queryDTO.setIsNew(isNew);
        queryDTO.setIsHot(isHot);
        queryDTO.setIsFreeShipping(isFreeShipping);

        // 启动分页
        startPage();

        // 查询商品列表
        List<ProductListVO> list = mobileProductService.selectProductList(queryDTO);

        // 返回分页数据
        return getDataTable(list);
    }

    /**
     * 获取商品详情
     *
     * @param id 商品SPU ID
     * @return 商品详情（包含SKU信息、图片、参数等）
     */
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        MobileProductDetailVO detail = mobileProductService.selectProductDetail(id);

        if (detail == null)
        {
            return error("商品不存在或已下架");
        }

        return success(detail);
    }

    /**
     * 获取商品分类树
     *
     * @return 分类树形结构
     */
    @GetMapping("/categories")
    public AjaxResult categories()
    {
        // TODO: 实现分类树查询逻辑
        // List<CategoryTreeVO> tree = categoryService.selectCategoryTree();
        // return success(tree);

        return success("商品分类树接口 - 待实现");
    }

    /**
     * 获取品牌列表
     *
     * @return 品牌列表
     */
    @GetMapping("/brands")
    public AjaxResult brands()
    {
        // TODO: 实现品牌列表查询逻辑
        // List<BrandVO> list = brandService.selectMobileBrandList();
        // return success(list);

        return success("品牌列表接口 - 待实现");
    }

    /**
     * 搜索商品（支持关键词、分类、品牌、价格区间等筛选）
     * 本质上与list接口功能相同，提供更语义化的搜索接口
     *
     * @param keyword 搜索关键词
     * @param categoryId 分类ID
     * @param brandId 品牌ID
     * @param minPrice 最低价格
     * @param maxPrice 最高价格
     * @param sortBy 排序方式（comprehensive, sales, price_asc, price_desc, new）
     * @return 商品搜索结果（分页）
     */
    @GetMapping("/search")
    public TableDataInfo search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String categoryId,
            @RequestParam(required = false) Long brandId,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false, defaultValue = "comprehensive") String sortBy)
    {
        // 构建查询参数DTO
        ProductListQueryDTO queryDTO = new ProductListQueryDTO();
        queryDTO.setKeyword(keyword);
        queryDTO.setCategoryId(categoryId);
        queryDTO.setBrandId(brandId);
        queryDTO.setMinPrice(minPrice);
        queryDTO.setMaxPrice(maxPrice);
        queryDTO.setSortBy(sortBy);

        // 启动分页
        startPage();

        // 查询商品列表
        List<ProductListVO> list = mobileProductService.selectProductList(queryDTO);

        // 返回分页数据
        return getDataTable(list);
    }

    /**
     * 获取商品SKU选择器数据
     * 用于前端SKU选择器组件 (vk-data-goods-sku-popup)
     *
     * @param spuId 商品SPU ID
     * @return SKU选择器数据（包含规格列表和SKU列表）
     */
    @GetMapping("/sku-selector/{spuId}")
    public AjaxResult getSkuSelectorData(@PathVariable("spuId") String spuId)
    {
        SkuSelectorVO data = mobileProductSkuService.getSkuSelectorData(spuId);
        return success(data);
    }
}

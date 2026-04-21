package com.ruoyi.product.domain.vo;

import java.util.List;

/**
 * SKU选择器数据VO
 * 用于 vk-data-goods-sku-popup 插件
 * 插件地址: https://ext.dcloud.net.cn/plugin?id=2848
 *
 * @author liaohui
 * @date 2025-11-17
 */
public class SkuSelectorVO {

    /**
     * 商品ID
     */
    private String _id;

    /**
     * 商品名称
     */
    private String name;

    /**
     * 商品主图
     */
    private String goods_thumb;

    /**
     * SKU列表
     */
    private List<SkuItem> sku_list;

    /**
     * 规格列表
     */
    private List<SpecItem> spec_list;

    /**
     * SKU项
     */
    public static class SkuItem {
        /**
         * SKU ID
         */
        private String _id;

        /**
         * 商品ID
         */
        private String goods_id;

        /**
         * 商品名称
         */
        private String goods_name;

        /**
         * SKU图片
         */
        private String image;

        /**
         * 价格（单位：分）
         * 注意：数据库存储的是元，需要乘以100转换为分
         */
        private Long price;

        /**
         * SKU规格值数组
         * 注意：数组顺序必须与 spec_list 的顺序对应
         * 例如：["红色", "128G", "公开版"] 对应 spec_list[0]="颜色", spec_list[1]="内存", spec_list[2]="版本"
         */
        private List<String> sku_name_arr;

        /**
         * 库存
         */
        private Long stock;

        // Getters and Setters
        public String get_id() {
            return _id;
        }

        public void set_id(String _id) {
            this._id = _id;
        }

        public String getGoods_id() {
            return goods_id;
        }

        public void setGoods_id(String goods_id) {
            this.goods_id = goods_id;
        }

        public String getGoods_name() {
            return goods_name;
        }

        public void setGoods_name(String goods_name) {
            this.goods_name = goods_name;
        }

        public String getImage() {
            return image;
        }

        public void setImage(String image) {
            this.image = image;
        }

        public Long getPrice() {
            return price;
        }

        public void setPrice(Long price) {
            this.price = price;
        }

        public List<String> getSku_name_arr() {
            return sku_name_arr;
        }

        public void setSku_name_arr(List<String> sku_name_arr) {
            this.sku_name_arr = sku_name_arr;
        }

        public Long getStock() {
            return stock;
        }

        public void setStock(Long stock) {
            this.stock = stock;
        }
    }

    /**
     * 规格项
     */
    public static class SpecItem {
        /**
         * 规格名称（如："颜色"、"内存"、"版本"）
         */
        private String name;

        /**
         * 规格值列表
         */
        private List<SpecValue> list;

        // Getters and Setters
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public List<SpecValue> getList() {
            return list;
        }

        public void setList(List<SpecValue> list) {
            this.list = list;
        }
    }

    /**
     * 规格值
     */
    public static class SpecValue {
        /**
         * 规格值名称（如："红色"、"128G"、"公开版"）
         */
        private String name;

        // Getters and Setters
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    // Getters and Setters
    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGoods_thumb() {
        return goods_thumb;
    }

    public void setGoods_thumb(String goods_thumb) {
        this.goods_thumb = goods_thumb;
    }

    public List<SkuItem> getSku_list() {
        return sku_list;
    }

    public void setSku_list(List<SkuItem> sku_list) {
        this.sku_list = sku_list;
    }

    public List<SpecItem> getSpec_list() {
        return spec_list;
    }

    public void setSpec_list(List<SpecItem> spec_list) {
        this.spec_list = spec_list;
    }
}

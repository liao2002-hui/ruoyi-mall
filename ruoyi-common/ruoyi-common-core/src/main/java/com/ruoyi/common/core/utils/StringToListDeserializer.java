package com.ruoyi.common.core.utils;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * 自定义Jackson反序列化器：将单个字符串或字符串数组统一转换为List<String>
 *
 * 使用场景：前端传递单个字符串时自动转换为包含一个元素的列表
 *
 * 示例:
 * - 输入: "image.jpg" → 输出: ["image.jpg"]
 * - 输入: ["img1.jpg", "img2.jpg"] → 输出: ["img1.jpg", "img2.jpg"]
 *
 * @author liaohui
 * @date 2025-11-24
 */
public class StringToListDeserializer extends JsonDeserializer<List<String>> {

    @Override
    public List<String> deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        List<String> result = new ArrayList<>();

        JsonToken currentToken = p.getCurrentToken();

        if (currentToken == JsonToken.VALUE_STRING) {
            // 单个字符串：转换为包含一个元素的列表
            String value = p.getText();
            if (value != null && !value.trim().isEmpty()) {
                result.add(value);
            }
        } else if (currentToken == JsonToken.START_ARRAY) {
            // 数组：逐个读取元素
            while (p.nextToken() != JsonToken.END_ARRAY) {
                String value = p.getText();
                if (value != null && !value.trim().isEmpty()) {
                    result.add(value);
                }
            }
        } else {
            // 其他情况：返回空列表
            return result;
        }

        return result;
    }
}

package com.ruoyi.product.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.ruoyi.common.core.utils.StringToListDeserializer;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 商家资质DTO
 *
 * @author liaohui
 * @date 2025-11-18
 */
public class MerchantQualificationDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 资质类型: 1-营业执照, 2-行业资质, 3-授权书
     */
    @NotNull(message = "资质类型不能为空")
    private Integer qualificationType;

    /**
     * 资质名称
     */
    @NotBlank(message = "资质名称不能为空")
    private String qualificationName;

    /**
     * 资质编号
     */
    private String qualificationNo;

    /**
     * 资质图片URL列表（支持单个字符串或数组）
     */
    @NotNull(message = "资质图片不能为空")
    @JsonDeserialize(using = StringToListDeserializer.class)
    private List<String> qualificationImages;

    /**
     * 有效期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date expireDate;

    // Getter and Setter methods

    public Integer getQualificationType() {
        return qualificationType;
    }

    public void setQualificationType(Integer qualificationType) {
        this.qualificationType = qualificationType;
    }

    public String getQualificationName() {
        return qualificationName;
    }

    public void setQualificationName(String qualificationName) {
        this.qualificationName = qualificationName;
    }

    public String getQualificationNo() {
        return qualificationNo;
    }

    public void setQualificationNo(String qualificationNo) {
        this.qualificationNo = qualificationNo;
    }

    public List<String> getQualificationImages() {
        return qualificationImages;
    }

    public void setQualificationImages(List<String> qualificationImages) {
        this.qualificationImages = qualificationImages;
    }

    public Date getExpireDate() {
        return expireDate;
    }

    public void setExpireDate(Date expireDate) {
        this.expireDate = expireDate;
    }

    @Override
    public String toString() {
        return "MerchantQualificationDTO{" +
                "qualificationType=" + qualificationType +
                ", qualificationName='" + qualificationName + '\'' +
                ", qualificationNo='" + qualificationNo + '\'' +
                ", qualificationImages=" + qualificationImages +
                ", expireDate=" + expireDate +
                '}';
    }
}

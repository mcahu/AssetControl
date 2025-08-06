package com.systop.asset.entity;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 资产维修详情对象
 *
 */
public class RepairDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;


    /** 维修详情id*/
    private Long id;

    /** 维修单ID*/
    private Long repairId;

    /** 资产ID */
    private Long assetsId;

    /** 资产图片 */
    private String pic;

    /** 资产名称 */
    private String name;

    /** 分类ID */
    private Long categoryId;

    /** 资产编码 */
    private String assetCode;

    /** 设备序列号 */
    private String serialNumber;

    /** 型号规格 */
    private String model;

    /** 位置ID */
    private Long locationId;

    /** 耗材ID */
    private Long materialId;

    /** 仓库ID */
    private Long warehousId;


    /**
     * 资产状态
     */
    private Integer status;

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getRepairId() {
        return repairId;
    }

    public void setRepairId(Long repairId) {
        this.repairId = repairId;
    }

    public Long getAssetsId() {
        return assetsId;
    }

    public void setAssetsId(Long assetsId) {
        this.assetsId = assetsId;
    }

    public String getPic() {
        return pic;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public String getAssetCode() {
        return assetCode;
    }

    public void setAssetCode(String assetCode) {
        this.assetCode = assetCode;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Long getLocationId() {
        return locationId;
    }

    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }

    public Long getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public Long getWarehousId() {
        return warehousId;
    }

    public void setWarehousId(Long warehousId) {
        this.warehousId = warehousId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("repairId", getRepairId())
                .append("assetsId", getAssetsId())
                .append("pic", getPic())
                .append("name", getName())
                .append("categoryId", getCategoryId())
                .append("assetCode", getAssetCode())
                .append("serialNumber", getSerialNumber())
                .append("model", getModel())
                .append("locationId", getLocationId())
                .append("materialId", getMaterialId())
                .append("warehousId", getWarehousId())
                .toString();
    }

}


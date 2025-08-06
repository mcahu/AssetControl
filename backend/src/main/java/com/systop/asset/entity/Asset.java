package com.systop.asset.entity;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 资产清单对象 Assets
 *
 * @author 孙伟光
 * @date 2025-06-25
 */
public class Asset extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 资产ID */
    private Long id;

    /** 资产编码 */
    private String assetCode;

    /** 设备序列号 */
    private String serialNumber;

    /** 型号规格 */
    private String model;

    /** 资产名称 */
    private String name;

    /** 分类ID */
    private Long categoryId;

    /** 状态 0-闲置 1-领用中 2-使用中 3-维修中 4-已报废 5-其他 */
    private Integer status;

    /** 位置ID */
    private Long locationId;

    /** 部门ID */
    private Long deptId;

    /** 二维码 */
    private String qrcode;

    /** 批次号 */
    private String batchNumber;

    /** 负责人ID */
    private Long principal;

    /** 采购成本 */
    private BigDecimal purchaseCost;

    /** 采购日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date purchaseDate;

    /** 图片 */
    private String pic;

    /** 计量单位 */
    private String unit;

    /** 领用人ID */
    private Long assignedTo;

    /** 软删除标记 */
    private Integer isDeleted;


    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setAssetCode(String assetCode)
    {
        this.assetCode = assetCode;
    }

    public String getAssetCode()
    {
        return assetCode;
    }
    public void setSerialNumber(String serialNumber)
    {
        this.serialNumber = serialNumber;
    }

    public String getSerialNumber()
    {
        return serialNumber;
    }
    public void setModel(String model)
    {
        this.model = model;
    }

    public String getModel()
    {
        return model;
    }
    public void setName(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }
    public void setCategoryId(Long categoryId)
    {
        this.categoryId = categoryId;
    }

    public Long getCategoryId()
    {
        return categoryId;
    }
    public void setStatus(Integer status)
    {
        this.status = status;
    }

    public Integer getStatus()
    {
        return status;
    }
    public void setLocationId(Long locationId)
    {
        this.locationId = locationId;
    }

    public Long getLocationId()
    {
        return locationId;
    }
    public void setDeptId(Long deptId)
    {
        this.deptId = deptId;
    }

    public Long getDeptId()
    {
        return deptId;
    }
    public void setQrcode(String qrcode)
    {
        this.qrcode = qrcode;
    }

    public String getQrcode()
    {
        return qrcode;
    }
    public void setBatchNumber(String batchNumber)
    {
        this.batchNumber = batchNumber;
    }

    public String getBatchNumber()
    {
        return batchNumber;
    }
    public void setPrincipal(Long principal)
    {
        this.principal = principal;
    }

    public Long getPrincipal()
    {
        return principal;
    }
    public void setPurchaseCost(BigDecimal purchaseCost)
    {
        this.purchaseCost = purchaseCost;
    }

    public BigDecimal getPurchaseCost()
    {
        return purchaseCost;
    }
    public void setPurchaseDate(Date purchaseDate)
    {
        this.purchaseDate = purchaseDate;
    }

    public Date getPurchaseDate()
    {
        return purchaseDate;
    }
    public void setPic(String pic)
    {
        this.pic = pic;
    }

    public String getPic()
    {
        return pic;
    }
    public void setAssignedTo(Long assignedTo)
    {
        this.assignedTo = assignedTo;
    }

    public Long getAssignedTo()
    {
        return assignedTo;
    }
    public void setIsDeleted(Integer isDeleted)
    {
        this.isDeleted = isDeleted;
    }

    public Integer getIsDeleted()
    {
        return isDeleted;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getUnit() {
        return unit;
    }
}
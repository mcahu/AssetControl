package com.systop.asset.entity.vo;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class CheckAssetVo extends AssetVo {

    /** 盘点单明细ID */
    private Long inventoryCheckDetailId;

    /** 盘点单ID */
    // ( "盘点单ID")
    private Long checkId;

    /** 资产ID */
    // ( "资产ID")
    private Long assetId;

    /** 实际位置ID */
    // ( "实际位置ID")
    private Long foundLocationId;


    /** 实际数量 */
    // ( "实际数量")
    private Long actualQuantity;

    /** 实际状态 0-闲置 1-使用中 2-维修中 3-已报废 4-已处置 */
    // ( "实际状态 0-闲置 1-使用中 2-维修中 3-已报废 4-已处置")
    private Integer actualStatus;

    /** 差异数量 */
    // ( "差异数量")
    private Long difference;

    /** 差异说明 */
    // ( "差异说明")
    private String discrepancyNote;

    public void setInventoryCheckDetailId(Long inventoryCheckDetailId)
    {
        this.inventoryCheckDetailId = inventoryCheckDetailId;
    }

    public Long getInventoryCheckDetailId()
    {
        return inventoryCheckDetailId;
    }
    public void setCheckId(Long checkId)
    {
        this.checkId = checkId;
    }

    public Long getCheckId()
    {
        return checkId;
    }
    public void setAssetId(Long assetId)
    {
        this.assetId = assetId;
    }

    public Long getAssetId()
    {
        return assetId;
    }
    public void setFoundLocationId(Long foundLocationId)
    {
        this.foundLocationId = foundLocationId;
    }

    public Long getFoundLocationId()
    {
        return foundLocationId;
    }

    public void setActualQuantity(Long actualQuantity)
    {
        this.actualQuantity = actualQuantity;
    }

    public Long getActualQuantity()
    {
        return actualQuantity;
    }
    public void setActualStatus(Integer actualStatus)
    {
        this.actualStatus = actualStatus;
    }

    public Integer getActualStatus()
    {
        return actualStatus;
    }
    public void setDifference(Long difference)
    {
        this.difference = difference;
    }

    public Long getDifference()
    {
        return difference;
    }

    public void setDiscrepancyNote(String discrepancyNote)
    {
        this.discrepancyNote = discrepancyNote;
    }

    public String getDiscrepancyNote()
    {
        return discrepancyNote;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("inventoryCheckDetailId", getInventoryCheckDetailId())
                .append("checkId", getCheckId())
                .append("assetId", getAssetId())
                .append("foundLocationId", getFoundLocationId())
                .append("locationId", getLocationId())
                .append("actualQuantity", getActualQuantity())
                .append("status", getStatus())
                .append("difference", getDifference())
                .append("discrepancyNote", getDiscrepancyNote())
                .toString();
    }
}

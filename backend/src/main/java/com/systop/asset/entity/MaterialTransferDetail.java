package com.systop.asset.entity;

import lombok.Data;

@Data
public class MaterialTransferDetail {
    /**
     * 调拨单明细ID
     */
    private long transferDetailId;
    /**
     * 调拨单ID
     */
    private long transferId;
    /**
     * 耗材ID
     */
    private Long materialId;
    /**
     * 耗材编码
     */
    private String materialCode;

    /**
     * 耗材名称
     */
    private String materialName;
    /**
     * 耗材单位
     */
    private String serialUnit;
    /**
     * 耗材分类
     */
    private String materialCategory;
    /** 耗材分类ID*/
    private Long categoryId;

    /**
     * 型号规格
     */
    private String materialSpecification;
    /*单耗材调拨数量*/
    private int transferCount;



}

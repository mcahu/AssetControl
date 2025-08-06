package com.systop.asset.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

/**
 * 耗材出库详情vo
 */
@Data
public class MaterialBorrowVo {
    /** 出库详情id*/
    private long detailId;
    /** 耗材ID*/
    private long materialId;
    /**耗材编码*/
    private String code;
    /**耗材名称*/
    private String name;
    /** 规格型号*/
    private String specification;
    /** 单位*/
    private String unit;
    /**耗材类别*/
    private String categoryName;
    /**仓库名称*/
    private String warehouseName;
    /**当前库存数量*/
    private Long quantity;
    /**出库数量*/
    private Integer materialNum;
    /**出库备注*/
    private String materialDesc;
}

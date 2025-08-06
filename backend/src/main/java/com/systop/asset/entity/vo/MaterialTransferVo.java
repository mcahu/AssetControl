package com.systop.asset.entity.vo;

import com.systop.asset.entity.MaterialTransfer;
import com.systop.asset.entity.MaterialTransferDetail;
import lombok.Data;

import java.util.List;

@Data
public class MaterialTransferVo {
    private int id;
    private int total;
    /**
     * 调出仓库ID
     */
    private Long fromWarehouseId;
    /*** 调入仓库ID*/
    private Long toWarehouseId;
    private String remark;
    private Long lockStatus;
    /**
     * 调拨耗材列表
     */
    private List<MaterialTransfer> mTList;
    /**
     * 调拨耗材列表详情
     */
    private List<MaterialTransferDetail> materialTransferDetailList;
}

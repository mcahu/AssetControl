package com.systop.asset.service;

import com.systop.asset.entity.vo.MaterialTransferDetailVo;
import com.systop.asset.entity.vo.MaterialTransferVo;

public interface IMaterialTransferService {
    Long addMaterialTransfer(MaterialTransferVo materialTransferVo);

    MaterialTransferVo getMaterialTransferList(int page, int pageSize, String orderNo);

    MaterialTransferDetailVo getMaterialTransferDeatilList(int id);

    int upMTStatus(int mtId, int status);

}

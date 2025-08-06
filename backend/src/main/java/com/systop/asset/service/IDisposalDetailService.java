package com.systop.asset.service;

import java.util.List;
import com.systop.asset.entity.DisposalDetail;

/**
 * 处置单明细Service接口
 * 
 * @author mc
 * @date 2025-07-03
 */
public interface IDisposalDetailService 
{
    /**
     * 查询处置单明细
     * 
     * @param id 处置单明细主键
     * @return 处置单明细
     */
    public DisposalDetail selectDisposalDetailById(Long id);

    /**
     * 查询处置单明细列表
     * 
     * @param disposalDetail 处置单明细
     * @return 处置单明细集合
     */
    public List<DisposalDetail> selectDisposalDetailList(DisposalDetail disposalDetail);

    /**
     * 新增处置单明细
     * 
     * @param disposalDetail 处置单明细
     * @return 结果
     */
    public int insertDisposalDetail(DisposalDetail disposalDetail);

    /**
     * 修改处置单明细
     * 
     * @param disposalDetail 处置单明细
     * @return 结果
     */
    public int updateDisposalDetail(DisposalDetail disposalDetail);

    /**
     * 批量删除处置单明细
     * 
     * @param ids 需要删除的处置单明细主键集合
     * @return 结果
     */
    public int deleteDisposalDetailByIds(Long[] ids);

    /**
     * 删除处置单明细信息
     * 
     * @param id 处置单明细主键
     * @return 结果
     */
    public int deleteDisposalDetailById(Long id);
}

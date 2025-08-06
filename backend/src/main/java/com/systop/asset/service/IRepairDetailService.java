package com.systop.asset.service;

import java.util.List;
import com.systop.asset.entity.RepairDetail;

/**
 * 资产维修记录详情Service接口
 * 
 * @author cc
 * @date 2025-07-07
 */
public interface IRepairDetailService 
{
    /**
     * 查询资产维修记录详情
     * 
     * @param id 资产维修记录详情主键
     * @return 资产维修记录详情
     */
    public RepairDetail selectRepairDetailById(Long id);

    /**
     * 查询资产维修记录详情列表
     * 
     * @param repairDetail 资产维修记录详情
     * @return 资产维修记录详情集合
     */
    public List<RepairDetail> selectRepairDetailList(RepairDetail repairDetail);

    /**
     * 新增资产维修记录详情
     * 
     * @param repairDetail 资产维修记录详情
     * @return 结果
     */
    public int insertRepairDetail(RepairDetail repairDetail);

    /**
     * 修改资产维修记录详情
     * 
     * @param repairDetail 资产维修记录详情
     * @return 结果
     */
    public int updateRepairDetail(RepairDetail repairDetail);

    /**
     * 批量删除资产维修记录详情
     * 
     * @param ids 需要删除的资产维修记录详情主键集合
     * @return 结果
     */
    public int deleteRepairDetailByIds(Long[] ids);

    /**
     * 删除资产维修记录详情信息
     * 
     * @param id 资产维修记录详情主键
     * @return 结果
     */
    public int deleteRepairDetailById(Long id);
}

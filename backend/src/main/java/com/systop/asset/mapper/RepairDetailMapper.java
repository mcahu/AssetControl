package com.systop.asset.mapper;

import java.util.List;
import com.systop.asset.entity.RepairDetail;

/**
 * 资产维修记录详情Mapper接口
 * 
 * @author cc
 * @date 2025-07-07
 */
public interface RepairDetailMapper 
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
     * 删除资产维修记录详情
     * 
     * @param id 资产维修记录详情主键
     * @return 结果
     */
    public int deleteRepairDetailById(Long id);

    /**
     * 批量删除资产维修记录详情
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteRepairDetailByIds(Long[] ids);


    /**
     * 批量插入资产维修记录详情
     *
     * @param repairDetails 资产维修记录详情集合
     * @return 批量插入结果
     */
    public int insertRepairBatch(List<RepairDetail> repairDetails);
}

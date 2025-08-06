package com.systop.asset.mapper;

import java.util.List;
import com.systop.asset.entity.Repair;
import com.systop.asset.entity.vo.AssetFixVO;

/**
 * 资产维修记录Mapper接口
 * 
 * @author cc
 * @date 2025-07-04
 */
public interface RepairMapper 
{
    /**
     * 查询资产维修记录
     * 
     * @param id 资产维修记录主键
     * @return 资产维修记录
     */
    public Repair selectRepairById(Long id);

    /**
     * 查询资产维修记录列表
     * 
     * @param repair 资产维修记录
     * @return 资产维修记录集合
     */
    public List<Repair> selectRepairList(Repair repair);

    /**
     * 新增资产维修记录
     * 
     * @param repair 资产维修记录
     * @return 结果
     */
    public int insertRepair(Repair repair);

    /**
     * 修改资产维修记录
     * 
     * @param repair 资产维修记录
     * @return 结果
     */
    public int updateRepair(Repair repair);

    /**
     * 删除资产维修记录
     * 
     * @param id 资产维修记录主键
     * @return 结果
     */
    public int deleteRepairById(Long id);

    /**
     * 批量删除资产维修记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteRepairByIds(Long[] ids);

    /**
     * 查询资产维修记录详情
     * @param id
     * @return
     */
    public AssetFixVO selectDetail(String id);
}

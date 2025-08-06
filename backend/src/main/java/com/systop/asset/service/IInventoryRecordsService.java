package com.systop.asset.service;

import java.util.List;
import com.systop.asset.entity.InventoryRecords;

/**
 * 资产盘点记录Service接口
 * 
 * @author lsp
 * @date 2025-07-07
 */
public interface IInventoryRecordsService 
{
    /**
     * 查询资产盘点记录
     * 
     * @param id 资产盘点记录主键
     * @return 资产盘点记录
     */
    public InventoryRecords selectInventoryRecordsById(Long id);

    /**
     * 查询资产盘点记录列表
     * 
     * @param inventoryRecords 资产盘点记录
     * @return 资产盘点记录集合
     */
    public List<InventoryRecords> selectInventoryRecordsList(InventoryRecords inventoryRecords);

    /**
     * 新增资产盘点记录
     * 
     * @param inventoryRecords 资产盘点记录
     * @return 结果
     */
    public int insertInventoryRecords(InventoryRecords inventoryRecords);

    /**
     * 修改资产盘点记录
     * 
     * @param inventoryRecords 资产盘点记录
     * @return 结果
     */
    public int updateInventoryRecords(InventoryRecords inventoryRecords);

    /**
     * 批量删除资产盘点记录
     * 
     * @param ids 需要删除的资产盘点记录主键集合
     * @return 结果
     */
    public int deleteInventoryRecordsByIds(Long[] ids);

    /**
     * 删除资产盘点记录信息
     * 
     * @param id 资产盘点记录主键
     * @return 结果
     */
    public int deleteInventoryRecordsById(Long id);
}

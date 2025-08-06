package com.systop.asset.mapper;

import java.util.List;
import java.util.Map;

import com.systop.asset.entity.Inventory;

/**
 * 库存Mapper接口
 * 
 * @author mu
 * @date 2025-07-04
 */
public interface InventoryMapper 
{
    /**
     * 查询库存
     * 
     * @param id 库存主键
     * @return 库存
     */
    public Inventory selectInventoryById(Long id);

    /**
     * 查询库存列表
     * 
     * @param inventory 库存
     * @return 库存集合
     */
    public List<Inventory> selectInventoryList(Inventory inventory);

    /**
     * 新增库存
     * 
     * @param inventory 库存
     * @return 结果
     */
    public int insertInventory(Inventory inventory);

    /**
     * 修改库存
     * 
     * @param inventory 库存
     * @return 结果
     */
    public int updateInventory(Inventory inventory);

    /**
     * 删除库存
     * 
     * @param id 库存主键
     * @return 结果
     */
    public int deleteInventoryById(Long id);

    /**
     * 批量删除库存
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteInventoryByIds(Long[] ids);

    /**
     * 根据耗材id更新库存
     * @param inventory
     * @return
     */
    int updateInventoryByMaterialId(Inventory inventory);

    /**
     * 查询库存预警列表（quantity <= lockQuantity）
     * @return 预警信息列表
     */
    List<Map<String, Object>> selectInventoryWarningList();
}

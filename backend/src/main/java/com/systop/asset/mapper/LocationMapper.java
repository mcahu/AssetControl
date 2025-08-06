package com.systop.asset.mapper;

import java.util.List;
import com.systop.asset.entity.Location;

/**
 * 资产位置Mapper接口
 * 
 * @author mc
 * @date 2025-06-25
 */
public interface LocationMapper 
{
    /**
     * 查询资产位置
     * 
     * @param id 资产位置主键
     * @return 资产位置
     */
    public Location selectLocationById(Long id);

    /**
     * 查询资产位置列表
     * 
     * @param location 资产位置
     * @return 资产位置集合
     */
    public List<Location> selectLocationList(Location location);

    /**
     * 新增资产位置
     * 
     * @param location 资产位置
     * @return 结果
     */
    public int insertLocation(Location location);

    /**
     * 修改资产位置
     * 
     * @param location 资产位置
     * @return 结果
     */
    public int updateLocation(Location location);

    /**
     * 删除资产位置
     * 
     * @param id 资产位置主键
     * @return 结果
     */
    public int deleteLocationById(Long id);

    /**
     * 批量删除资产位置
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLocationByIds(Long[] ids);
    /**
     * 根据名称查询资产位置
     * @param locationName
     * @return
     */
    public Location selectLocationByName(String locationName);
}

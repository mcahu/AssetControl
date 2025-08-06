package com.systop.asset.mapper;

import java.util.List;
import com.systop.asset.entity.MaterialCategory;

/**
 * 耗材类别Mapper接口
 * 
 * @author mc
 * @date 2025-06-26
 */
public interface MaterialCategoryMapper 
{
    /**
     * 查询耗材类别
     * 
     * @param id 耗材类别主键
     * @return 耗材类别
     */
    public MaterialCategory selectMaterialCategoryById(Long id);

    /**
     * 查询耗材类别列表
     * 
     * @param materialCategory 耗材类别
     * @return 耗材类别集合
     */
    public List<MaterialCategory> selectMaterialCategoryList(MaterialCategory materialCategory);

    /**
     * 新增耗材类别
     * 
     * @param materialCategory 耗材类别
     * @return 结果
     */
    public int insertMaterialCategory(MaterialCategory materialCategory);

    /**
     * 修改耗材类别
     * 
     * @param materialCategory 耗材类别
     * @return 结果
     */
    public int updateMaterialCategory(MaterialCategory materialCategory);

    /**
     * 删除耗材类别
     * 
     * @param id 耗材类别主键
     * @return 结果
     */
    public int deleteMaterialCategoryById(Long id);

    /**
     * 批量删除耗材类别
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMaterialCategoryByIds(Long[] ids);
    /**
     * 根据名称查询
     * @param name
     * @return
     */
    public MaterialCategory selectMaterialCategoryByName(String name);
}

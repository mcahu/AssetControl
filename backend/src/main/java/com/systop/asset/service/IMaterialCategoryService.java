package com.systop.asset.service;

import java.util.List;
import com.systop.asset.entity.MaterialCategory;

/**
 * 耗材类别Service接口
 * 
 * @author mc
 * @date 2025-06-26
 */
public interface IMaterialCategoryService 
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
     * 批量删除耗材类别
     * 
     * @param ids 需要删除的耗材类别主键集合
     * @return 结果
     */
    public int deleteMaterialCategoryByIds(Long[] ids);

    /**
     * 删除耗材类别信息
     * 
     * @param id 耗材类别主键
     * @return 结果
     */
    public int deleteMaterialCategoryById(Long id);
    /**
     * 查询所有耗材类别
     * @param materialCategory
     * @return
     */
    public List<MaterialCategory> getCategory(MaterialCategory materialCategory);
}

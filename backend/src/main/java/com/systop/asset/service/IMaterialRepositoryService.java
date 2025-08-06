package com.systop.asset.service;

import java.util.List;
import com.systop.asset.entity.MaterialRepository;

/**
 * 耗材仓库Service接口
 * 
 * @author mc
 * @date 2025-06-26
 */
public interface IMaterialRepositoryService 
{
    /**
     * 查询耗材仓库
     * 
     * @param id 耗材仓库主键
     * @return 耗材仓库
     */
    public MaterialRepository selectMaterialRepositoryById(Long id);

    /**
     * 查询耗材仓库列表
     * 
     * @param materialRepository 耗材仓库
     * @return 耗材仓库集合
     */
    public List<MaterialRepository> selectMaterialRepositoryList(MaterialRepository materialRepository);

    /**
     * 新增耗材仓库
     * 
     * @param materialRepository 耗材仓库
     * @return 结果
     */
    public int insertMaterialRepository(MaterialRepository materialRepository);

    /**
     * 修改耗材仓库
     * 
     * @param materialRepository 耗材仓库
     * @return 结果
     */
    public int updateMaterialRepository(MaterialRepository materialRepository);

    /**
     * 批量删除耗材仓库
     * 
     * @param ids 需要删除的耗材仓库主键集合
     * @return 结果
     */
    public int deleteMaterialRepositoryByIds(Long[] ids);

    /**
     * 删除耗材仓库信息
     * 
     * @param id 耗材仓库主键
     * @return 结果
     */
    public int deleteMaterialRepositoryById(Long id);

    /**
     * 查询所有耗材仓库
     * @param materialRepository
     * @return
     */
    public List<MaterialRepository> getRepository(MaterialRepository materialRepository);
}
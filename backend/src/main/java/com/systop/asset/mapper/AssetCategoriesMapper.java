package com.systop.asset.mapper;

import java.util.List;
import com.systop.asset.entity.AssetCategories;

/**
 * 资产分类Mapper接口
 * 
 * @author mc
 * @date 2025-06-24
 */
public interface AssetCategoriesMapper 
{
    /**
     * 查询资产分类
     * 
     * @param id 资产分类主键
     * @return 资产分类
     */
    public AssetCategories selectAssetCategoriesById(Long id);

    /**
     * 查询资产分类列表
     * 
     * @param assetCategories 资产分类
     * @return 资产分类集合
     */
    public List<AssetCategories> selectAssetCategoriesList(AssetCategories assetCategories);

    /**
     * 新增资产分类
     * 
     * @param assetCategories 资产分类
     * @return 结果
     */
    public int insertAssetCategories(AssetCategories assetCategories);

    /**
     * 修改资产分类
     * 
     * @param assetCategories 资产分类
     * @return 结果
     */
    public int updateAssetCategories(AssetCategories assetCategories);

    /**
     * 删除资产分类
     * 
     * @param id 资产分类主键
     * @return 结果
     */
    public int deleteAssetCategoriesById(Long id);

    /**
     * 批量删除资产分类
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAssetCategoriesByIds(Long[] ids);
    /**
     * 根据名称查询资产分类
     * @param name
     * @return
     */
    public AssetCategories selectAssetCategoriesByName(String  name);
}

package com.systop.asset.service;

import java.util.List;
import com.systop.asset.entity.AssetCategories;
import com.systop.asset.entity.vo.AssetCategoryVo;

/**
 * 资产分类Service接口
 * 
 * @author mc
 * @date 2025-06-24
 */
public interface IAssetCategoriesService 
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
     * 批量删除资产分类
     * 
     * @param ids 需要删除的资产分类主键集合
     * @return 结果
     */
    public int deleteAssetCategoriesByIds(Long[] ids);

    /**
     * 删除资产分类信息
     * 
     * @param id 资产分类主键
     * @return 结果
     */
    public int deleteAssetCategoriesById(Long id);
    /**
     * 获取资产分类树形结构
     * @param assetCategories
     * @return
     */
    public List<AssetCategories> getCategories(AssetCategories assetCategories);
    /**
     * 获取所有资产分类
     * @param assetCategories
     * @return
     */
    public List<AssetCategoryVo> allList(AssetCategories assetCategories);
}

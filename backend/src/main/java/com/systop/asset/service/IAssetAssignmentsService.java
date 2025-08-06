package com.systop.asset.service;

import java.util.List;
import com.systop.asset.entity.AssetAssignments;
import com.systop.asset.entity.vo.AssetAssignmentVO;

/**
 * 资产领用记录Service接口
 * 
 * @author mc
 * @date 2025-06-30
 */
public interface IAssetAssignmentsService 
{
    /**
     * 查询资产领用记录
     * 
     * @param id 资产领用记录主键
     * @return 资产领用记录
     */
    public AssetAssignments selectAssetAssignmentsById(Long id);

    /**
     * 查询资产领用记录列表
     * 
     * @param assetAssignments 资产领用记录
     * @return 资产领用记录集合
     */
    public List<AssetAssignments> selectAssetAssignmentsList(AssetAssignments assetAssignments);

    /**
     * 新增资产领用记录
     * 
     * @param assetAssignments 资产领用记录
     * @return 结果
     */
    public int insertAssetAssignments(AssetAssignments assetAssignments);

    /**
     * 修改资产领用记录
     * 
     * @param assetAssignments 资产领用记录
     * @return 结果
     */
    public int updateAssetAssignments(AssetAssignments assetAssignments);

    /**
     * 批量删除资产领用记录
     * 
     * @param ids 需要删除的资产领用记录主键集合
     * @return 结果
     */
    public int deleteAssetAssignmentsByIds(Long[] ids);

    /**
     * 删除资产领用记录信息
     * 
     * @param id 资产领用记录主键
     * @return 结果
     */
    public int deleteAssetAssignmentsById(Long id);

    /**
     * 查询资产领用记录详情
     * @param id
     * @return
     */
    public AssetAssignmentVO selectDetail(String id);
    /**
     * 查询资产归还记录详情
     * @param id
     * @return
     */
    public AssetAssignmentVO selectDetailAll(String id);

    /**
     *
     * @param assetAssignments
     * @return
     */
    public int insertAssetAssignmentsByMaterial(AssetAssignments assetAssignments);

    /**
     * 耗材出库详情查询
     * @param id
     * @param type
     * @return
     */
    public AssetAssignmentVO selectDetailByMaterial(String id, Integer type);

    /**
     * 查询耗材领用记录列表
     * @param assetAssignments
     * @return
     */
    List<AssetAssignments> selectAssetAssignmentsListByMaterial(AssetAssignments assetAssignments);

    /**
     * 查询耗材领用记录列表-小程序
     * @param assetAssignments
     * @return
     */
    List<AssetAssignments> materialListByWechat(AssetAssignments assetAssignments);

    /**
     * 小程序新增资产借用
     * @param assetAssignments
     * @return
     */
    public int insertAssetAssignmentsByWechat(AssetAssignments assetAssignments);
}

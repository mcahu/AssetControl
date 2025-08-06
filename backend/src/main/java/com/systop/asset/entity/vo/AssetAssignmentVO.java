package com.systop.asset.entity.vo;

import java.util.List;

/**
 * 领用详情列表
 */
public class AssetAssignmentVO {
    private Long id;
    private Integer useStatus;
    private String createTime;
    /**领用人*/
    private String username;
    /**领用部门*/
    private String deptName;
    private String expectedReturn;
    /**仓库*/
    private String locationName;
    /**备注*/
    private String usagePurpose;
    /**经办人*/
    private String operatorName;

    // 一对多的明细列表
    private List<AssetAssignmentDetailVO> assets;

    //耗材借用
    private List<MaterialBorrowVo> materialBorrowVoList;

    public List<MaterialBorrowVo> getMaterialBorrowVoList() {
        return materialBorrowVoList;
    }

    public void setMaterialBorrowVoList(List<MaterialBorrowVo> materialBorrowVoList) {
        this.materialBorrowVoList = materialBorrowVoList;
    }

    public String getOperatorName() {
        return operatorName;
    }

    public void setOperatorName(String operatorName) {
        this.operatorName = operatorName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getUseStatus() {
        return useStatus;
    }

    public void setUseStatus(Integer useStatus) {
        this.useStatus = useStatus;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getExpectedReturn() {
        return expectedReturn;
    }

    public void setExpectedReturn(String expectedReturn) {
        this.expectedReturn = expectedReturn;
    }

    public String getLocationName() {
        return locationName;
    }

    public void setLocationName(String locationName) {
        this.locationName = locationName;
    }

    public String getUsagePurpose() {
        return usagePurpose;
    }

    public void setUsagePurpose(String usagePurpose) {
        this.usagePurpose = usagePurpose;
    }

    public List<AssetAssignmentDetailVO> getAssets() {
        return assets;
    }

    public void setAssets(List<AssetAssignmentDetailVO> assets) {
        this.assets = assets;
    }
}

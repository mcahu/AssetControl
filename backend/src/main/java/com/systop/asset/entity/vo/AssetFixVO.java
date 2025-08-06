package com.systop.asset.entity.vo;

import java.util.List;

public class AssetFixVO {
    private Long id;
    private String createTime;
    private String username;
    private String deptName;
    private String expectedReturn;
    private String locationName;
    private String faultDesc;

    private List<AssetFixDetailVO> assets;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getFaultDesc() {
        return faultDesc;
    }

    public void setFaultDesc(String faultDesc) {
        this.faultDesc = faultDesc;
    }

    public List<AssetFixDetailVO> getAssets() {
        return assets;
    }

    public void setAssets(List<AssetFixDetailVO> assets) {
        this.assets = assets;
    }
}

package com.systop.asset.entity.vo;

/**
 * 资产位置展示数据
 */
public class LocationVo {
    /**编号**/
    private Long id;
    /**当前位置名称**/
    private String locationName;
    /**父位置名称**/
    private String parentLocationName;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLocationName() {
        return locationName;
    }

    public void setLocationName(String locationName) {
        this.locationName = locationName;
    }

    public String getParentLocationName() {
        return parentLocationName;
    }

    public void setParentLocationName(String parentLocationName) {
        this.parentLocationName = parentLocationName;
    }
}

package com.systop.asset.entity.vo;

/**
 * 资产分类展示数据
 */
public class AssetCategoryVo {
    /**资产分类id**/
    private Long id;
    /**当前分类名称**/
    private String name;
    /**上级分类名称**/
    private String parentName;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getParentName() {
        return parentName;
    }

    public void setParentName(String parentName) {
        this.parentName = parentName;
    }
}

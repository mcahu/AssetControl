package com.systop.asset.entity;


/**
 * 耗材仓库对象 material_repository
 * 
 * @author cc
 * @date 2025-06-26
 */
public class MaterialRepository extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 耗材仓库ID */
    private Long id;

    /** 仓库名称 */
    private String name;

    /** 仓库地址 */
    private String location;

    /** 仓库负责人 */
    private String manager;

    /** 联系电话 */
    private String phone;

    /** 仓库备注 */
    private String remark;


    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setLocation(String location)
    {
        this.location = location;
    }

    public String getLocation()
    {
        return location;
    }

    public void setManager(String manager)
    {
        this.manager = manager;
    }

    public String getManager()
    {
        return manager;
    }

    public void setPhone(String phone)
    {
        this.phone = phone;
    }

    public String getPhone()
    {
        return phone;
    }

    public void setRemark(String remark)
    {
        this.remark = remark;
    }

    public String getRemark()
    {
        return remark;
    }
}

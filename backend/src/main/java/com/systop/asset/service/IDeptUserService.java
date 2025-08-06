package com.systop.asset.service;

import java.util.List;
import com.systop.asset.entity.DeptUser;

/**
 * 部门人员组织架构Service接口
 * 
 * @author lsp
 * @date 2025-06-26
 */
public interface IDeptUserService 
{
    /**
     * 查询部门人员组织架构
     * 
     * @param id 部门人员组织架构主键
     * @return 部门人员组织架构
     */
    public DeptUser selectDeptUserById(Long id);

    /**
     * 查询部门人员组织架构列表
     * 
     * @param deptUser 部门人员组织架构
     * @return 部门人员组织架构集合
     */
    public List<DeptUser> selectDeptUserList(DeptUser deptUser);

    /**
     * 新增部门人员组织架构
     * 
     * @param deptUser 部门人员组织架构
     * @return 结果
     */
    public int insertDeptUser(DeptUser deptUser);

    /**
     * 修改部门人员组织架构
     * 
     * @param deptUser 部门人员组织架构
     * @return 结果
     */
    public int updateDeptUser(DeptUser deptUser);

    /**
     * 批量删除部门人员组织架构
     * 
     * @param ids 需要删除的部门人员组织架构主键集合
     * @return 结果
     */
    public int deleteDeptUserByIds(Long[] ids);

    /**
     * 删除部门人员组织架构信息
     * 
     * @param id 部门人员组织架构主键
     * @return 结果
     */
    public int deleteDeptUserById(Long id);
}

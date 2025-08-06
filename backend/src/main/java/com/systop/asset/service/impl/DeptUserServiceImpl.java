package com.systop.asset.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.systop.asset.mapper.DeptUserMapper;
import com.systop.asset.entity.DeptUser;
import com.systop.asset.service.IDeptUserService;

/**
 * 部门人员组织架构Service业务层处理
 * 
 * @author lsp
 * @date 2025-06-26
 */
@Service
public class DeptUserServiceImpl implements IDeptUserService 
{
    @Autowired
    private DeptUserMapper deptUserMapper;

    /**
     * 查询部门人员组织架构
     * 
     * @param id 部门人员组织架构主键
     * @return 部门人员组织架构
     */
    @Override
    public DeptUser selectDeptUserById(Long id)
    {
        return deptUserMapper.selectDeptUserById(id);
    }

    /**
     * 查询部门人员组织架构列表
     * 
     * @param deptUser 部门人员组织架构
     * @return 部门人员组织架构
     */
    @Override
    public List<DeptUser> selectDeptUserList(DeptUser deptUser)
    {
        return deptUserMapper.selectDeptUserList(deptUser);
    }

    /**
     * 新增部门人员组织架构
     * 
     * @param deptUser 部门人员组织架构
     * @return 结果
     */
    @Override
    public int insertDeptUser(DeptUser deptUser)
    {
        return deptUserMapper.insertDeptUser(deptUser);
    }

    /**
     * 修改部门人员组织架构
     * 
     * @param deptUser 部门人员组织架构
     * @return 结果
     */
    @Override
    public int updateDeptUser(DeptUser deptUser)
    {
        return deptUserMapper.updateDeptUser(deptUser);
    }

    /**
     * 批量删除部门人员组织架构
     * 
     * @param ids 需要删除的部门人员组织架构主键
     * @return 结果
     */
    @Override
    public int deleteDeptUserByIds(Long[] ids)
    {
        return deptUserMapper.deleteDeptUserByIds(ids);
    }

    /**
     * 删除部门人员组织架构信息
     * 
     * @param id 部门人员组织架构主键
     * @return 结果
     */
    @Override
    public int deleteDeptUserById(Long id)
    {
        return deptUserMapper.deleteDeptUserById(id);
    }
}

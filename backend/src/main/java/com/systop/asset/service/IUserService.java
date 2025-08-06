package com.systop.asset.service;

import java.util.List;
import com.systop.asset.entity.User;

/**
 * 系统用户基础信息Service接口
 *
 * @date 2025-06-20
 */
public interface IUserService
{
    /**
     * 查询系统用户基础信息
     * 
     * @param id 系统用户基础信息主键
     * @return 系统用户基础信息
     */
    public User selectUserById(Long id);


    /**
     * 查询系统用户基础信息
     *
     * @param username 系统用户名称
     * @return 系统用户基础信息
     */
    public User selectUserByUsername(String username);

    /**
     * 查询系统用户基础信息列表
     * 
     * @param user 系统用户基础信息
     * @return 系统用户基础信息集合
     */
    public List<User> selectUserList(User user);

    /**
     * 新增系统用户基础信息
     * 
     * @param user 系统用户基础信息
     * @return 结果
     */
    public int insertUser(User user);

    /**
     * 修改系统用户基础信息
     * 
     * @param user 系统用户基础信息
     * @return 结果
     */
    public int updateUser(User user);

    /**
     * 批量删除系统用户基础信息
     * 
     * @param ids 需要删除的系统用户基础信息主键集合
     * @return 结果
     */
    public int deleteUserByIds(Long[] ids);

    /**
     * 删除系统用户基础信息信息
     * 
     * @param id 系统用户基础信息主键
     * @return 结果
     */
    public int deleteUserById(Long id);
}

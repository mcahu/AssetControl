package com.systop.asset.mapper;

import java.util.List;
import com.systop.asset.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 系统用户基础信息Mapper接口
 *
 * @date 2025-06-20
 */
@Mapper
public interface UserMapper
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
     * @param username 系统用户基础信息主键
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
     * 删除系统用户基础信息
     * 
     * @param id 系统用户基础信息主键
     * @return 结果
     */
    public int deleteUserById(Long id);

    /**
     * 批量删除系统用户基础信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUserByIds(Long[] ids);
}

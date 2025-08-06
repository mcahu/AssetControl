package com.systop.asset.service;

import com.systop.asset.entity.AssetAssignments;
import com.systop.asset.entity.Process;
import com.systop.asset.entity.vo.ProcessVo;

import java.util.List;

/**
 * 审批列表Service接口
 * 
 * @author mu
 * @date 2025-06-24
 */
public interface IProcessService 
{
    /**
     * 查询审批列表
     * 
     * @param id 审批列表主键
     * @return 审批列表
     */
    public Process selectProcessById(Long id);

    /**
     * 查询审批列表列表
     * 
     * @param process 审批列表
     * @return 审批列表集合
     */
    public List<Process> selectProcessList(Process process);

    /**
     * 新增审批列表
     * 
     * @param process 审批列表
     * @return 结果
     */
    public int insertProcess(Process process);

    /**
     * 修改审批列表
     * 
     * @param process 审批列表
     * @return 结果
     */
    public int updateProcess(Process process);

    /**
     * 批量删除审批列表
     * 
     * @param ids 需要删除的审批列表主键集合
     * @return 结果
     */
    public int deleteProcessByIds(Long[] ids);

    /**
     * 删除审批列表信息
     * 
     * @param id 审批列表主键
     * @return 结果
     */
    public int deleteProcessById(Long id);

    /**
     * 发起申请
     * @param vo 申请参数
     */
    public void publishProcess(ProcessVo vo);

    /**
     * 流程审批
     * @param vo 审批数据
     */
    public void approveProcess(ProcessVo vo);



    /**
     * 撤销审核
     * @param processId
     * @param userId
     */
    public void revokeProcess(Long processId, Long userId);
    /**
     * 查询待审批列表
     * @param vo 查询条件
     * @return
     */
    ProcessVo findPendingTaskList(ProcessVo vo);
    /**
     * 查询已处理
     * @param vo 查询条件
     * @return
     */
    ProcessVo findProcessedTaskList(ProcessVo vo);

    /**
     * 查询我发起
     * @param vo 查询条件
     * @return
     */
    ProcessVo findInitiateTaskList(ProcessVo vo);

    /**
     * 查询员工申请列表
     * @param vo
     * @return
     */
    List<ProcessVo> getEmpProcessList(ProcessVo vo);
}

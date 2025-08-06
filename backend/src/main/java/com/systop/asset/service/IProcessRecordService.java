package com.systop.asset.service;

import com.systop.asset.entity.ProcessRecord;

import java.util.List;

/**
 * 审批记录Service接口
 * 
 * @author mu
 * @date 2025-06-24
 */
public interface IProcessRecordService 
{
    /**
     * 查询审批记录
     * 
     * @param id 审批记录主键
     * @return 审批记录
     */
    public ProcessRecord selectProcessRecordById(Long id);

    /**
     * 查询审批记录列表
     * 
     * @param processRecord 审批记录
     * @return 审批记录集合
     */
    public List<ProcessRecord> selectProcessRecordList(ProcessRecord processRecord);

    /**
     * 新增审批记录
     * 
     * @param processRecord 审批记录
     * @return 结果
     */
    public int insertProcessRecord(ProcessRecord processRecord);

    /**
     * 修改审批记录
     * 
     * @param processRecord 审批记录
     * @return 结果
     */
    public int updateProcessRecord(ProcessRecord processRecord);

    /**
     * 批量删除审批记录
     * 
     * @param ids 需要删除的审批记录主键集合
     * @return 结果
     */
    public int deleteProcessRecordByIds(Long[] ids);

    /**
     * 删除审批记录信息
     * 
     * @param id 审批记录主键
     * @return 结果
     */
    public int deleteProcessRecordById(Long id);
}

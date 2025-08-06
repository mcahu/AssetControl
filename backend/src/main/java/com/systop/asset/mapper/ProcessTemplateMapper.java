package com.systop.asset.mapper;

import com.systop.asset.entity.ProcessTemplate;

import java.util.List;

/**
 * 审批模板Mapper接口
 * 
 * @author mu
 * @date 2025-06-24
 */
public interface ProcessTemplateMapper 
{
    /**
     * 查询审批模板
     * 
     * @param id 审批模板主键
     * @return 审批模板
     */
    public ProcessTemplate selectProcessTemplateById(Long id);

    /**
     * 查询审批模板列表
     * 
     * @param processTemplate 审批模板
     * @return 审批模板集合
     */
    public List<ProcessTemplate> selectProcessTemplateList(ProcessTemplate processTemplate);

    /**
     * 新增审批模板
     * 
     * @param processTemplate 审批模板
     * @return 结果
     */
    public int insertProcessTemplate(ProcessTemplate processTemplate);

    /**
     * 修改审批模板
     * 
     * @param processTemplate 审批模板
     * @return 结果
     */
    public int updateProcessTemplate(ProcessTemplate processTemplate);

    /**
     * 删除审批模板
     * 
     * @param id 审批模板主键
     * @return 结果
     */
    public int deleteProcessTemplateById(Long id);

    /**
     * 批量删除审批模板
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProcessTemplateByIds(Long[] ids);
}

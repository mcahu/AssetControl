package com.systop.asset.entity;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

/**
 * 审批对象 process
 *
 * @author mu
 * @date 2025-06-24
 */
@Data
public class Process extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 审批id */
    private Long id;
    /** 审批单据编号 */
    private String code;
    /** 审批类型 */
    private String processType;
    /** 申请用户id */
    private Long userId;
    /** 申请用户部门id */
    private Long deptId;
    /** 审批模板id */
    private Long processTemplateId;
    /** 业务id */
    private Long businessId;
    /** 标题 */
    private String title;
    /** 描述 */
    private String description;
    /** 流程实例id */
    private String processInstanceId;
    /** 当前审批人 */
    private String currentAuditor;
    /** 状态（0：默认 1：审批中 2：审批通过 3:撤回 -1：驳回） */
    private Integer status;
    /** 发起人 */
    private String startUserName;
    /** 发起部门 */
    private String startDeptName;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "Asia/Shanghai")
    private Date createTime;
    /**处理时间*/
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "Asia/Shanghai")
    private Date handleTime;
}


package com.systop.asset.entity;
/**
 * 审批记录对象 process_record
 *
 * @author mu
 * @date 2025-06-24
 */
public class ProcessRecord extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private Long id;

    /**
     * 审批流程id
     */
    private Long processId;

    /**
     * 审批描述
     */
    private String description;

    /**
     * 状态
     */
    private Long status;

    /**
     * 操作用户id
     */
    private Long operateUserId;

    /**
     * 操作用户
     */
    private String operateUser;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProcessId() {
        return processId;
    }

    public ProcessRecord() {
    }

    public void setProcessId(Long processId) {
        this.processId = processId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getStatus() {
        return status;
    }

    public void setStatus(Long status) {
        this.status = status;
    }

    public Long getOperateUserId() {
        return operateUserId;
    }

    public void setOperateUserId(Long operateUserId) {
        this.operateUserId = operateUserId;
    }

    public String getOperateUser() {
        return operateUser;
    }

    public void setOperateUser(String operateUser) {
        this.operateUser = operateUser;
    }

    public ProcessRecord(Long id, Long processId, String description, Long status, Long operateUserId) {
        this.id = id;
        this.processId = processId;
        this.description = description;
        this.status = status;
        this.operateUserId = operateUserId;
    }
}

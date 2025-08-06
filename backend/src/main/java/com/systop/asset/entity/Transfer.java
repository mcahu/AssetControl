package com.systop.asset.entity;

/**
 * <p>ClassName : Transfer</p>
 * <p>Description : </p>
 *
 * @author 孙伟光
 * @version 1.0
 * @date 2025/7/2 8:46
 */
public class Transfer extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 调拨ID */
    private Long id;

    /** 调拨单号 */
    private String orderNo;

    /** 调拨部门ID */
    private Long toDeptId;

    /** 调拨位置ID */
    private Long toLocationId;

    /** 状态 0-待调拨 1-部分调拨 2-已完成 3-已取消 */
    private Long status;

    /** 操作人ID */
    private Long operatorId;

    /** 操作人 */
    private String operator;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public Long getToDeptId() {
        return toDeptId;
    }

    public void setToDeptId(Long toDeptId) {
        this.toDeptId = toDeptId;
    }

    public Long getToLocationId() {
        return toLocationId;
    }

    public void setToLocationId(Long toLocationId) {
        this.toLocationId = toLocationId;
    }

    public Long getStatus() {
        return status;
    }

    public void setStatus(Long status) {
        this.status = status;
    }

    public Long getOperatorId() {
        return operatorId;
    }

    public void setOperatorId(Long operatorId) {
        this.operatorId = operatorId;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }
}

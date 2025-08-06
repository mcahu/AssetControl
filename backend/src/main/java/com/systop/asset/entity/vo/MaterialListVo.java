package com.systop.asset.entity.vo;

import com.systop.asset.entity.Material;
import lombok.Data;

import java.util.List;
@Data
public class MaterialListVo {
    //输出数据
    private Integer total;
    private List<Material> mList;

    //分页数据
    private Integer page;
    private Integer pageSize;
    private Integer offset;
    //查询条件
    /**仓库id*/
    private Long warehouseId;
    /**耗材名称*/
    private String name;
    /**耗材类别ID*/
    private Long categoryId;
}

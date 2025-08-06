package com.systop.asset.mapper;
import java.util.List;
import com.systop.asset.entity.MaterialRepository;


/**
 * 耗材仓库Mapper接口
*/
public interface MaterialRepositoryMapper {

    /**
     * 根据ID查询仓库
     * @param id 耗材仓库ID
     * @return 耗材仓库
    */
    public MaterialRepository selectMaterialRepositoryById(Long id);

    /**
     * 查询仓库列表
     * @param materialRepository 耗材仓库
     * @return 耗材仓库列表
    */
    public List<MaterialRepository> selectMaterialRepositoryList(MaterialRepository materialRepository);

    /**
     * 新增仓库
     * @param materialRepository 耗材仓库
     * @return 结果
    */
    public int insertMaterialRepository(MaterialRepository materialRepository);

    /**
     * 修改仓库
     * @param materialRepository 耗材仓库
     * @return 结果
    */
    public int updateMaterialRepository(MaterialRepository materialRepository);

    /**
     * 删除仓库
     * @param id 耗材仓库ID
     * @return 结果
    */
    public int deleteMaterialRepositoryById(Long id);

    /**
     * 批量删除仓库
     * @param ids 需要删除的数据ID
     * @return 结果
    */
    public int deleteMaterialRepositoryByIds(Long[] ids);
}
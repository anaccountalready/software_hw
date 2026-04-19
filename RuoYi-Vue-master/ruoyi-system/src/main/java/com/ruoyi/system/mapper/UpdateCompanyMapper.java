package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.UpdateCompany;

/**
 * 更新公司信息管理Mapper接口
 * 
 * @author zyq
 * @date 2024-05-26
 */
public interface UpdateCompanyMapper 
{
    /**
     * 查询更新公司信息管理
     * 
     * @param updateId 更新公司信息管理主键
     * @return 更新公司信息管理
     */
    public UpdateCompany selectUpdateCompanyByUpdateId(Long updateId);

    /**
     * 查询更新公司信息管理列表
     * 
     * @param updateCompany 更新公司信息管理
     * @return 更新公司信息管理集合
     */
    public List<UpdateCompany> selectUpdateCompanyList(UpdateCompany updateCompany);

    /**
     * 新增更新公司信息管理
     * 
     * @param updateCompany 更新公司信息管理
     * @return 结果
     */
    public int insertUpdateCompany(UpdateCompany updateCompany);

    /**
     * 修改更新公司信息管理
     * 
     * @param updateCompany 更新公司信息管理
     * @return 结果
     */
    public int updateUpdateCompany(UpdateCompany updateCompany);

    /**
     * 删除更新公司信息管理
     * 
     * @param updateId 更新公司信息管理主键
     * @return 结果
     */
    public int deleteUpdateCompanyByUpdateId(Long updateId);

    /**
     * 批量删除更新公司信息管理
     * 
     * @param updateIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUpdateCompanyByUpdateIds(Long[] updateIds);
}

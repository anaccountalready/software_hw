package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.Company;

/**
 * 公司信息管理Mapper接口
 * 
 * @author ruoyi
 * @date 2024-05-22
 */
public interface CompanyMapper 
{
    /**
     * 所有公司信息
     */
    public List<Company> selectCompanyAll();
    /**
     * 查询公司信息管理
     * 
     * @param companyId 公司信息管理主键
     * @return 公司信息管理
     */
    public Company selectCompanyByCompanyId(Long companyId);

    /**
     * 查询公司信息管理列表
     * 
     * @param company 公司信息管理
     * @return 公司信息管理集合
     */
    public List<Company> selectCompanyList(Company company);

    /**
     * 新增公司信息管理
     * 
     * @param company 公司信息管理
     * @return 结果
     */
    public int insertCompany(Company company);

    /**
     * 修改公司信息管理
     * 
     * @param company 公司信息管理
     * @return 结果
     */
    public int updateCompany(Company company);

    /**
     * 删除公司信息管理
     * 
     * @param companyId 公司信息管理主键
     * @return 结果
     */
    public int deleteCompanyByCompanyId(Long companyId);

    /**
     * 批量删除公司信息管理
     * 
     * @param companyIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCompanyByCompanyIds(Long[] companyIds);
}

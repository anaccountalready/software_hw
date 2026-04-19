package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.RegisterCompany;

/**
 * 注册公司信息管理Service接口
 * 
 * @author ruoyi
 * @date 2024-05-24
 */
public interface IRegisterCompanyService 
{
    /**
     * 查询注册公司信息管理
     * 
     * @param registerCompanyId 注册公司信息管理主键
     * @return 注册公司信息管理
     */
    public RegisterCompany selectRegisterCompanyByRegisterCompanyId(Long registerCompanyId);

    /**
     * 查询注册公司信息管理列表
     * 
     * @param registerCompany 注册公司信息管理
     * @return 注册公司信息管理集合
     */
    public List<RegisterCompany> selectRegisterCompanyList(RegisterCompany registerCompany);

    /**
     * 新增注册公司信息管理
     * 
     * @param registerCompany 注册公司信息管理
     * @return 结果
     */
    public int insertRegisterCompany(RegisterCompany registerCompany);

    /**
     * 修改注册公司信息管理
     * 
     * @param registerCompany 注册公司信息管理
     * @return 结果
     */
    public int updateRegisterCompany(RegisterCompany registerCompany);

    /**
     * 批量删除注册公司信息管理
     * 
     * @param registerCompanyIds 需要删除的注册公司信息管理主键集合
     * @return 结果
     */
    public int deleteRegisterCompanyByRegisterCompanyIds(Long[] registerCompanyIds);

    /**
     * 删除注册公司信息管理信息
     * 
     * @param registerCompanyId 注册公司信息管理主键
     * @return 结果
     */
    public int deleteRegisterCompanyByRegisterCompanyId(Long registerCompanyId);
}

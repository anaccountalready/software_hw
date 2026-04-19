package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.UpdateCompanyMapper;
import com.ruoyi.system.domain.UpdateCompany;
import com.ruoyi.system.service.IUpdateCompanyService;

/**
 * 更新公司信息管理Service业务层处理
 * 
 * @author zyq
 * @date 2024-05-26
 */
@Service
public class UpdateCompanyServiceImpl implements IUpdateCompanyService 
{
    @Autowired
    private UpdateCompanyMapper updateCompanyMapper;

    /**
     * 查询更新公司信息管理
     * 
     * @param updateId 更新公司信息管理主键
     * @return 更新公司信息管理
     */
    @Override
    public UpdateCompany selectUpdateCompanyByUpdateId(Long updateId)
    {
        return updateCompanyMapper.selectUpdateCompanyByUpdateId(updateId);
    }

    /**
     * 查询更新公司信息管理列表
     * 
     * @param updateCompany 更新公司信息管理
     * @return 更新公司信息管理
     */
    @Override
    public List<UpdateCompany> selectUpdateCompanyList(UpdateCompany updateCompany)
    {
        return updateCompanyMapper.selectUpdateCompanyList(updateCompany);
    }

    /**
     * 新增更新公司信息管理
     * 
     * @param updateCompany 更新公司信息管理
     * @return 结果
     */
    @Override
    public int insertUpdateCompany(UpdateCompany updateCompany)
    {
        return updateCompanyMapper.insertUpdateCompany(updateCompany);
    }

    /**
     * 修改更新公司信息管理
     * 
     * @param updateCompany 更新公司信息管理
     * @return 结果
     */
    @Override
    public int updateUpdateCompany(UpdateCompany updateCompany)
    {
        return updateCompanyMapper.updateUpdateCompany(updateCompany);
    }

    /**
     * 批量删除更新公司信息管理
     * 
     * @param updateIds 需要删除的更新公司信息管理主键
     * @return 结果
     */
    @Override
    public int deleteUpdateCompanyByUpdateIds(Long[] updateIds)
    {
        return updateCompanyMapper.deleteUpdateCompanyByUpdateIds(updateIds);
    }

    /**
     * 删除更新公司信息管理信息
     * 
     * @param updateId 更新公司信息管理主键
     * @return 结果
     */
    @Override
    public int deleteUpdateCompanyByUpdateId(Long updateId)
    {
        return updateCompanyMapper.deleteUpdateCompanyByUpdateId(updateId);
    }
}

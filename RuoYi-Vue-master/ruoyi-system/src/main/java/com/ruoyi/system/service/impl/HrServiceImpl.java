package com.ruoyi.system.service.impl;

import java.util.List;

import com.ruoyi.system.domain.Company;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.HrMapper;
import com.ruoyi.system.domain.Hr;
import com.ruoyi.system.service.IHrService;

/**
 * HR信息管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-21
 */
@Service
public class HrServiceImpl implements IHrService 
{
    @Autowired
    private HrMapper hrMapper;
    /**
     * 查询HR信息管理
     * 
     * @param hrId HR信息管理主键
     * @return HR信息管理
     */
    @Override
    public Hr selectHrByHrId(Long hrId)
    {
        return hrMapper.selectHrByHrId(hrId);
    }
    @Override
    public Hr selectHrByHrphone(String hrTel){return hrMapper.selectHrByHrphone(hrTel);}
    /**
     * 查询HR信息管理列表
     * 
     * @param hr HR信息管理
     * @return HR信息管理
     */
    @Override
    public List<Hr> selectHrList(Hr hr)
    {
        return hrMapper.selectHrList(hr);
    }

    /**
     * 新增HR信息管理
     * 
     * @param hr HR信息管理
     * @return 结果
     */
    @Override
    public int insertHr(Hr hr)
    {
        return hrMapper.insertHr(hr);
    }

    /**
     * 修改HR信息管理
     * 
     * @param hr HR信息管理
     * @return 结果
     */
    @Override
    public int updateHr(Hr hr)
    {
        return hrMapper.updateHr(hr);
    }

    /**
     * 批量删除HR信息管理
     * 
     * @param hrIds 需要删除的HR信息管理主键
     * @return 结果
     */
    @Override
    public int deleteHrByHrIds(Long[] hrIds)
    {
        return hrMapper.deleteHrByHrIds(hrIds);
    }

    /**
     * 删除HR信息管理信息
     * 
     * @param hrId HR信息管理主键
     * @return 结果
     */
    @Override
    public int deleteHrByHrId(Long hrId)
    {
        return hrMapper.deleteHrByHrId(hrId);
    }
}

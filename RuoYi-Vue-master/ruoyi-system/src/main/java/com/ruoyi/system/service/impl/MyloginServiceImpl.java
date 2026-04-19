package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.MyloginMapper;
import com.ruoyi.system.domain.Mylogin;
import com.ruoyi.system.service.IMyloginService;

/**
 * 系统访问记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-25
 */
@Service
public class MyloginServiceImpl implements IMyloginService 
{
    @Autowired
    private MyloginMapper myloginMapper;

    /**
     * 查询系统访问记录
     * 
     * @param infoId 系统访问记录主键
     * @return 系统访问记录
     */
    @Override
    public Mylogin selectMyloginByInfoId(Long infoId)
    {
        return myloginMapper.selectMyloginByInfoId(infoId);
    }

    /**
     * 查询系统访问记录列表
     * 
     * @param mylogin 系统访问记录
     * @return 系统访问记录
     */
    @Override
    public List<Mylogin> selectMyloginList(Mylogin mylogin)
    {
        return myloginMapper.selectMyloginList(mylogin);
    }

    /**
     * 新增系统访问记录
     * 
     * @param mylogin 系统访问记录
     * @return 结果
     */
    @Override
    public int insertMylogin(Mylogin mylogin)
    {
        return myloginMapper.insertMylogin(mylogin);
    }

    /**
     * 修改系统访问记录
     * 
     * @param mylogin 系统访问记录
     * @return 结果
     */
    @Override
    public int updateMylogin(Mylogin mylogin)
    {
        return myloginMapper.updateMylogin(mylogin);
    }

    /**
     * 批量删除系统访问记录
     * 
     * @param infoIds 需要删除的系统访问记录主键
     * @return 结果
     */
    @Override
    public int deleteMyloginByInfoIds(Long[] infoIds)
    {
        return myloginMapper.deleteMyloginByInfoIds(infoIds);
    }

    /**
     * 删除系统访问记录信息
     * 
     * @param infoId 系统访问记录主键
     * @return 结果
     */
    @Override
    public int deleteMyloginByInfoId(Long infoId)
    {
        return myloginMapper.deleteMyloginByInfoId(infoId);
    }
}

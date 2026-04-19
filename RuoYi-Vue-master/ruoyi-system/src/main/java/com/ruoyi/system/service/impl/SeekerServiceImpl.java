package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SeekerMapper;
import com.ruoyi.system.domain.Seeker;
import com.ruoyi.system.service.ISeekerService;

/**
 * 求职者信息管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-22
 */
@Service
public class SeekerServiceImpl implements ISeekerService 
{
    @Autowired
    private SeekerMapper seekerMapper;

    /**
     * 查询求职者信息管理
     * 
     * @param seekerId 求职者信息管理主键
     * @return 求职者信息管理
     */
    @Override
    public Seeker selectSeekerBySeekerId(Long seekerId)
    {
        return seekerMapper.selectSeekerBySeekerId(seekerId);
    }
    @Override
    public Seeker selectSeekerBySeekerTel(String seekerTel){return seekerMapper.selectSeekerBySeekerTel(seekerTel);}

    /**
     * 查询求职者信息管理列表
     * 
     * @param seeker 求职者信息管理
     * @return 求职者信息管理
     */
    @Override
    public List<Seeker> selectSeekerList(Seeker seeker)
    {
        return seekerMapper.selectSeekerList(seeker);
    }

    /**
     * 新增求职者信息管理
     * 
     * @param seeker 求职者信息管理
     * @return 结果
     */
    @Override
    public int insertSeeker(Seeker seeker)
    {
        return seekerMapper.insertSeeker(seeker);
    }

    /**
     * 修改求职者信息管理
     * 
     * @param seeker 求职者信息管理
     * @return 结果
     */
    @Override
    public int updateSeeker(Seeker seeker)
    {
        return seekerMapper.updateSeeker(seeker);
    }

    /**
     * 批量删除求职者信息管理
     * 
     * @param seekerIds 需要删除的求职者信息管理主键
     * @return 结果
     */
    @Override
    public int deleteSeekerBySeekerIds(Long[] seekerIds)
    {
        return seekerMapper.deleteSeekerBySeekerIds(seekerIds);
    }

    /**
     * 删除求职者信息管理信息
     * 
     * @param seekerId 求职者信息管理主键
     * @return 结果
     */
    @Override
    public int deleteSeekerBySeekerId(Long seekerId)
    {
        return seekerMapper.deleteSeekerBySeekerId(seekerId);
    }
}

package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.JobSeekerRelationMapper;
import com.ruoyi.system.domain.JobSeekerRelation;
import com.ruoyi.system.service.IJobSeekerRelationService;

/**
 * 简历投递状态管理Service业务层处理
 * 
 * @author zyq
 * @date 2024-05-26
 */
@Service
public class JobSeekerRelationServiceImpl implements IJobSeekerRelationService 
{
    @Autowired
    private JobSeekerRelationMapper jobSeekerRelationMapper;

    /**
     * 查询简历投递状态管理
     * 
     * @param relationId 简历投递状态管理主键
     * @return 简历投递状态管理
     */
    @Override
    public JobSeekerRelation selectJobSeekerRelationByRelationId(Long relationId)
    {
        return jobSeekerRelationMapper.selectJobSeekerRelationByRelationId(relationId);
    }

    /**
     * 查询简历投递状态管理列表
     * 
     * @param jobSeekerRelation 简历投递状态管理
     * @return 简历投递状态管理
     */
    @Override
    public List<JobSeekerRelation> selectJobSeekerRelationList(JobSeekerRelation jobSeekerRelation)
    {
        return jobSeekerRelationMapper.selectJobSeekerRelationList(jobSeekerRelation);
    }

    /**
     * 新增简历投递状态管理
     * 
     * @param jobSeekerRelation 简历投递状态管理
     * @return 结果
     */
    @Override
    public int insertJobSeekerRelation(JobSeekerRelation jobSeekerRelation)
    {
        return jobSeekerRelationMapper.insertJobSeekerRelation(jobSeekerRelation);
    }

    /**
     * 修改简历投递状态管理
     * 
     * @param jobSeekerRelation 简历投递状态管理
     * @return 结果
     */
    @Override
    public int updateJobSeekerRelation(JobSeekerRelation jobSeekerRelation)
    {
        return jobSeekerRelationMapper.updateJobSeekerRelation(jobSeekerRelation);
    }

    /**
     * 批量删除简历投递状态管理
     * 
     * @param relationIds 需要删除的简历投递状态管理主键
     * @return 结果
     */
    @Override
    public int deleteJobSeekerRelationByRelationIds(Long[] relationIds)
    {
        return jobSeekerRelationMapper.deleteJobSeekerRelationByRelationIds(relationIds);
    }

    /**
     * 删除简历投递状态管理信息
     * 
     * @param relationId 简历投递状态管理主键
     * @return 结果
     */
    @Override
    public int deleteJobSeekerRelationByRelationId(Long relationId)
    {
        return jobSeekerRelationMapper.deleteJobSeekerRelationByRelationId(relationId);
    }

    @Override
    public int countJobSeekerRelationByConditions(JobSeekerRelation jobSeekerRelation){
        return jobSeekerRelationMapper.countJobSeekerRelationByConditions(jobSeekerRelation);
    }
}

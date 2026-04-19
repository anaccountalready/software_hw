package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.Job;

/**
 * 职位信息管理Mapper接口
 * 
 * @author ruoyi
 * @date 2024-05-22
 */
public interface JobMapper 
{
    /**
     * 查询职位信息管理
     * 
     * @param jobId 职位信息管理主键
     * @return 职位信息管理
     */
    public Job selectJobByJobId(Long jobId);

    /**
     * 查询职位信息管理列表
     * 
     * @param job 职位信息管理
     * @return 职位信息管理集合
     */
    public List<Job> selectJobList(Job job);

    public List<Job> selectAllJobs();

    /**
     * 新增职位信息管理
     * 
     * @param job 职位信息管理
     * @return 结果
     */
    public int insertJob(Job job);

    /**
     * 修改职位信息管理
     * 
     * @param job 职位信息管理
     * @return 结果
     */
    public int updateJob(Job job);

    /**
     * 删除职位信息管理
     * 
     * @param jobId 职位信息管理主键
     * @return 结果
     */
    public int deleteJobByJobId(Long jobId);

    /**
     * 批量删除职位信息管理
     * 
     * @param jobIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteJobByJobIds(Long[] jobIds);
}

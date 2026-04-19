package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.Seeker;

/**
 * 求职者信息管理Service接口
 * 
 * @author ruoyi
 * @date 2024-05-22
 */
public interface ISeekerService 
{
    /**
     * 查询求职者信息管理
     * 
     * @param seekerId 求职者信息管理主键
     * @return 求职者信息管理
     */
    public Seeker selectSeekerBySeekerId(Long seekerId);
    public Seeker selectSeekerBySeekerTel(String seekerTel);
    /**
     * 查询求职者信息管理列表
     * 
     * @param seeker 求职者信息管理
     * @return 求职者信息管理集合
     */
    public List<Seeker> selectSeekerList(Seeker seeker);

    /**
     * 新增求职者信息管理
     * 
     * @param seeker 求职者信息管理
     * @return 结果
     */
    public int insertSeeker(Seeker seeker);

    /**
     * 修改求职者信息管理
     * 
     * @param seeker 求职者信息管理
     * @return 结果
     */
    public int updateSeeker(Seeker seeker);

    /**
     * 批量删除求职者信息管理
     * 
     * @param seekerIds 需要删除的求职者信息管理主键集合
     * @return 结果
     */
    public int deleteSeekerBySeekerIds(Long[] seekerIds);

    /**
     * 删除求职者信息管理信息
     * 
     * @param seekerId 求职者信息管理主键
     * @return 结果
     */
    public int deleteSeekerBySeekerId(Long seekerId);
}

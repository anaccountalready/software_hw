package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SeekerPdfRelationMapper;
import com.ruoyi.system.domain.SeekerPdfRelation;
import com.ruoyi.system.service.ISeekerPdfRelationService;

/**
 * 求职者pdf简历信息管理Service业务层处理
 *
 * @author ruoyi
 * @date 2024-06-28
 */
@Service
public class SeekerPdfRelationServiceImpl implements ISeekerPdfRelationService
{
    @Autowired
    private SeekerPdfRelationMapper seekerPdfRelationMapper;

    /**
     * 查询求职者pdf简历信息管理
     *
     * @param seekerId 求职者pdf简历信息管理主键
     * @return 求职者pdf简历信息管理
     */
    @Override
    public SeekerPdfRelation selectSeekerPdfRelationBySeekerId(Long seekerId)
    {
        return seekerPdfRelationMapper.selectSeekerPdfRelationBySeekerId(seekerId);
    }

    /**
     * 查询求职者pdf简历信息管理列表
     *
     * @param seekerPdfRelation 求职者pdf简历信息管理
     * @return 求职者pdf简历信息管理
     */
    @Override
    public List<SeekerPdfRelation> selectSeekerPdfRelationList(SeekerPdfRelation seekerPdfRelation)
    {
        return seekerPdfRelationMapper.selectSeekerPdfRelationList(seekerPdfRelation);
    }

    /**
     * 新增求职者pdf简历信息管理
     *
     * @param seekerPdfRelation 求职者pdf简历信息管理
     * @return 结果
     */
    @Override
    public int insertSeekerPdfRelation(SeekerPdfRelation seekerPdfRelation)
    {
        return seekerPdfRelationMapper.insertSeekerPdfRelation(seekerPdfRelation);
    }

    /**
     * 修改求职者pdf简历信息管理
     *
     * @param seekerPdfRelation 求职者pdf简历信息管理
     * @return 结果
     */
    @Override
    public int updateSeekerPdfRelation(SeekerPdfRelation seekerPdfRelation)
    {
        return seekerPdfRelationMapper.updateSeekerPdfRelation(seekerPdfRelation);
    }

    /**
     * 批量删除求职者pdf简历信息管理
     *
     * @param seekerIds 需要删除的求职者pdf简历信息管理主键
     * @return 结果
     */
    @Override
    public int deleteSeekerPdfRelationBySeekerIds(Long[] seekerIds)
    {
        return seekerPdfRelationMapper.deleteSeekerPdfRelationBySeekerIds(seekerIds);
    }

    /**
     * 删除求职者pdf简历信息管理信息
     *
     * @param seekerId 求职者pdf简历信息管理主键
     * @return 结果
     */
    @Override
    public int deleteSeekerPdfRelationBySeekerId(Long seekerId)
    {
        return seekerPdfRelationMapper.deleteSeekerPdfRelationBySeekerId(seekerId);
    }
}

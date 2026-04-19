package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.SeekerPdfRelation;

/**
 * 求职者pdf简历信息管理Service接口
 *
 * @author ruoyi
 * @date 2024-06-28
 */
public interface ISeekerPdfRelationService
{
    /**
     * 查询求职者pdf简历信息管理
     *
     * @param seekerId 求职者pdf简历信息管理主键
     * @return 求职者pdf简历信息管理
     */
    public SeekerPdfRelation selectSeekerPdfRelationBySeekerId(Long seekerId);

    /**
     * 查询求职者pdf简历信息管理列表
     *
     * @param seekerPdfRelation 求职者pdf简历信息管理
     * @return 求职者pdf简历信息管理集合
     */
    public List<SeekerPdfRelation> selectSeekerPdfRelationList(SeekerPdfRelation seekerPdfRelation);

    /**
     * 新增求职者pdf简历信息管理
     *
     * @param seekerPdfRelation 求职者pdf简历信息管理
     * @return 结果
     */
    public int insertSeekerPdfRelation(SeekerPdfRelation seekerPdfRelation);

    /**
     * 修改求职者pdf简历信息管理
     *
     * @param seekerPdfRelation 求职者pdf简历信息管理
     * @return 结果
     */
    public int updateSeekerPdfRelation(SeekerPdfRelation seekerPdfRelation);

    /**
     * 批量删除求职者pdf简历信息管理
     *
     * @param seekerIds 需要删除的求职者pdf简历信息管理主键集合
     * @return 结果
     */
    public int deleteSeekerPdfRelationBySeekerIds(Long[] seekerIds);

    /**
     * 删除求职者pdf简历信息管理信息
     *
     * @param seekerId 求职者pdf简历信息管理主键
     * @return 结果
     */
    public int deleteSeekerPdfRelationBySeekerId(Long seekerId);
}

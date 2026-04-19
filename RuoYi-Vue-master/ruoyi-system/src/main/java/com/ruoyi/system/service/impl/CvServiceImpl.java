package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.CvMapper;
import com.ruoyi.system.domain.Cv;
import com.ruoyi.system.service.ICvService;

/**
 * 存放职位投递简历信息管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-22
 */
@Service
public class CvServiceImpl implements ICvService 
{
    @Autowired
    private CvMapper cvMapper;

    /**
     * 查询存放职位投递简历信息管理
     * 
     * @param jobId 存放职位投递简历信息管理主键
     * @return 存放职位投递简历信息管理
     */
    @Override
    public Cv selectCvByJobId(Long jobId)
    {
        return cvMapper.selectCvByJobId(jobId);
    }

    /**
     * 查询存放职位投递简历信息管理列表
     * 
     * @param cv 存放职位投递简历信息管理
     * @return 存放职位投递简历信息管理
     */
    @Override
    public List<Cv> selectCvList(Cv cv)
    {
        return cvMapper.selectCvList(cv);
    }

    /**
     * 新增存放职位投递简历信息管理
     * 
     * @param cv 存放职位投递简历信息管理
     * @return 结果
     */
    @Override
    public int insertCv(Cv cv)
    {
        return cvMapper.insertCv(cv);
    }

    /**
     * 修改存放职位投递简历信息管理
     * 
     * @param cv 存放职位投递简历信息管理
     * @return 结果
     */
    @Override
    public int updateCv(Cv cv)
    {
        return cvMapper.updateCv(cv);
    }

    /**
     * 批量删除存放职位投递简历信息管理
     * 
     * @param jobIds 需要删除的存放职位投递简历信息管理主键
     * @return 结果
     */
    @Override
    public int deleteCvByJobIds(Long[] jobIds)
    {
        return cvMapper.deleteCvByJobIds(jobIds);
    }

    /**
     * 删除存放职位投递简历信息管理信息
     * 
     * @param jobId 存放职位投递简历信息管理主键
     * @return 结果
     */
    @Override
    public int deleteCvByJobId(Long jobId)
    {
        return cvMapper.deleteCvByJobId(jobId);
    }
}

package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.Cv;

/**
 * 存放职位投递简历信息管理Mapper接口
 * 
 * @author ruoyi
 * @date 2024-05-22
 */
public interface CvMapper 
{
    /**
     * 查询存放职位投递简历信息管理
     * 
     * @param jobId 存放职位投递简历信息管理主键
     * @return 存放职位投递简历信息管理
     */
    public Cv selectCvByJobId(Long jobId);

    /**
     * 查询存放职位投递简历信息管理列表
     * 
     * @param cv 存放职位投递简历信息管理
     * @return 存放职位投递简历信息管理集合
     */
    public List<Cv> selectCvList(Cv cv);

    /**
     * 新增存放职位投递简历信息管理
     * 
     * @param cv 存放职位投递简历信息管理
     * @return 结果
     */
    public int insertCv(Cv cv);

    /**
     * 修改存放职位投递简历信息管理
     * 
     * @param cv 存放职位投递简历信息管理
     * @return 结果
     */
    public int updateCv(Cv cv);

    /**
     * 删除存放职位投递简历信息管理
     * 
     * @param jobId 存放职位投递简历信息管理主键
     * @return 结果
     */
    public int deleteCvByJobId(Long jobId);

    /**
     * 批量删除存放职位投递简历信息管理
     * 
     * @param jobIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCvByJobIds(Long[] jobIds);
}

package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.Hr;

/**
 * HR信息管理Mapper接口
 * 
 * @author ruoyi
 * @date 2024-05-21
 */
public interface HrMapper 
{
    /**
     * 查询HR信息管理
     * 
     * @param hrId HR信息管理主键
     * @return HR信息管理
     */
    public Hr selectHrByHrId(Long hrId);
    public Hr selectHrByHrphone(String hrTel);
    /**
     * 查询HR信息管理列表
     * 
     * @param hr HR信息管理
     * @return HR信息管理集合
     */
    public List<Hr> selectHrList(Hr hr);

    /**
     * 新增HR信息管理
     * 
     * @param hr HR信息管理
     * @return 结果
     */
    public int insertHr(Hr hr);

    /**
     * 修改HR信息管理
     * 
     * @param hr HR信息管理
     * @return 结果
     */
    public int updateHr(Hr hr);

    /**
     * 删除HR信息管理
     * 
     * @param hrId HR信息管理主键
     * @return 结果
     */
    public int deleteHrByHrId(Long hrId);

    /**
     * 批量删除HR信息管理
     * 
     * @param hrIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHrByHrIds(Long[] hrIds);
}

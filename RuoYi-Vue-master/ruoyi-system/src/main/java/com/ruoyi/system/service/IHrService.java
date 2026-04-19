package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.Hr;

/**
 * HR信息管理Service接口
 * 
 * @author ruoyi
 * @date 2024-05-21
 */
public interface IHrService 
{
    public Hr selectHrByHrphone(String hrTel);
    /**
     * 查询HR信息管理
     * 
     * @param hrId HR信息管理主键
     * @return HR信息管理
     */
    public Hr selectHrByHrId(Long hrId);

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
     * 批量删除HR信息管理
     * 
     * @param hrIds 需要删除的HR信息管理主键集合
     * @return 结果
     */
    public int deleteHrByHrIds(Long[] hrIds);

    /**
     * 删除HR信息管理信息
     * 
     * @param hrId HR信息管理主键
     * @return 结果
     */
    public int deleteHrByHrId(Long hrId);
}

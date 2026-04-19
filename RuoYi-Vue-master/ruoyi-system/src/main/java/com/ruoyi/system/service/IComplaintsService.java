package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.Complaints;

/**
 * 投诉处理Service接口
 * 
 * @author zyq
 * @date 2024-06-29
 */
public interface IComplaintsService 
{
    /**
     * 查询投诉处理
     * 
     * @param complaintsId 投诉处理主键
     * @return 投诉处理
     */
    public Complaints selectComplaintsByComplaintsId(Long complaintsId);

    /**
     * 查询投诉处理列表
     * 
     * @param complaints 投诉处理
     * @return 投诉处理集合
     */
    public List<Complaints> selectComplaintsList(Complaints complaints);

    /**
     * 新增投诉处理
     * 
     * @param complaints 投诉处理
     * @return 结果
     */
    public int insertComplaints(Complaints complaints);

    /**
     * 修改投诉处理
     * 
     * @param complaints 投诉处理
     * @return 结果
     */
    public int updateComplaints(Complaints complaints);

    /**
     * 批量删除投诉处理
     * 
     * @param complaintsIds 需要删除的投诉处理主键集合
     * @return 结果
     */
    public int deleteComplaintsByComplaintsIds(Long[] complaintsIds);

    /**
     * 删除投诉处理信息
     * 
     * @param complaintsId 投诉处理主键
     * @return 结果
     */
    public int deleteComplaintsByComplaintsId(Long complaintsId);
}

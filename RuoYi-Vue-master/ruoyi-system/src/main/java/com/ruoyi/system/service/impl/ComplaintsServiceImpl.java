package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ComplaintsMapper;
import com.ruoyi.system.domain.Complaints;
import com.ruoyi.system.service.IComplaintsService;

/**
 * 投诉处理Service业务层处理
 * 
 * @author zyq
 * @date 2024-06-29
 */
@Service
public class ComplaintsServiceImpl implements IComplaintsService 
{
    @Autowired
    private ComplaintsMapper complaintsMapper;

    /**
     * 查询投诉处理
     * 
     * @param complaintsId 投诉处理主键
     * @return 投诉处理
     */
    @Override
    public Complaints selectComplaintsByComplaintsId(Long complaintsId)
    {
        return complaintsMapper.selectComplaintsByComplaintsId(complaintsId);
    }

    /**
     * 查询投诉处理列表
     * 
     * @param complaints 投诉处理
     * @return 投诉处理
     */
    @Override
    public List<Complaints> selectComplaintsList(Complaints complaints)
    {
        return complaintsMapper.selectComplaintsList(complaints);
    }

    /**
     * 新增投诉处理
     * 
     * @param complaints 投诉处理
     * @return 结果
     */
    @Override
    public int insertComplaints(Complaints complaints)
    {
        return complaintsMapper.insertComplaints(complaints);
    }

    /**
     * 修改投诉处理
     * 
     * @param complaints 投诉处理
     * @return 结果
     */
    @Override
    public int updateComplaints(Complaints complaints)
    {
        return complaintsMapper.updateComplaints(complaints);
    }

    /**
     * 批量删除投诉处理
     * 
     * @param complaintsIds 需要删除的投诉处理主键
     * @return 结果
     */
    @Override
    public int deleteComplaintsByComplaintsIds(Long[] complaintsIds)
    {
        return complaintsMapper.deleteComplaintsByComplaintsIds(complaintsIds);
    }

    /**
     * 删除投诉处理信息
     * 
     * @param complaintsId 投诉处理主键
     * @return 结果
     */
    @Override
    public int deleteComplaintsByComplaintsId(Long complaintsId)
    {
        return complaintsMapper.deleteComplaintsByComplaintsId(complaintsId);
    }
}

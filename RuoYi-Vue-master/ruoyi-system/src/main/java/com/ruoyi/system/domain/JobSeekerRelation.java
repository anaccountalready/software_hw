package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 简历投递状态管理对象 job_seeker_relation
 * 
 * @author zyq
 * @date 2024-05-26
 */
public class JobSeekerRelation extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 投递对应关系ID */
    private Long relationId;

    /** 职位ID */
    @Excel(name = "职位ID")
    private Long jobId;

    /** hr的ID */
    @Excel(name = "hr的ID")
    private Long hrId;

    /** 求职者ID */
    @Excel(name = "求职者ID")
    private Long seekerId;

    /** 简历投递结果 */
    @Excel(name = "简历投递结果")
    private String cvResult;

    public void setRelationId(Long relationId) 
    {
        this.relationId = relationId;
    }

    public Long getRelationId() 
    {
        return relationId;
    }
    public void setJobId(Long jobId) 
    {
        this.jobId = jobId;
    }

    public Long getJobId() 
    {
        return jobId;
    }
    public void setHrId(Long hrId) 
    {
        this.hrId = hrId;
    }

    public Long getHrId() 
    {
        return hrId;
    }
    public void setSeekerId(Long seekerId) 
    {
        this.seekerId = seekerId;
    }

    public Long getSeekerId() 
    {
        return seekerId;
    }
    public void setCvResult(String cvResult) 
    {
        this.cvResult = cvResult;
    }

    public String getCvResult() 
    {
        return cvResult;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("relationId", getRelationId())
            .append("jobId", getJobId())
            .append("hrId", getHrId())
            .append("seekerId", getSeekerId())
            .append("cvResult", getCvResult())
            .toString();
    }
}

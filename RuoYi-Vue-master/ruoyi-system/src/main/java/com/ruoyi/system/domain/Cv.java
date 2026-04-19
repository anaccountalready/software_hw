package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 存放职位投递简历信息管理对象 cv
 * 
 * @author ruoyi
 * @date 2024-05-22
 */
public class Cv extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 职位ID */
    private Long jobId;

    /** 求职者ID */
    @Excel(name = "求职者ID")
    private Long seekerId;

    /** 简历pdf */
    @Excel(name = "简历pdf")
    private String seekerPdf;

    /** 简历投递结果 */
    @Excel(name = "简历投递结果")
    private String cvResult;

    public void setJobId(Long jobId) 
    {
        this.jobId = jobId;
    }

    public Long getJobId() 
    {
        return jobId;
    }
    public void setSeekerId(Long seekerId) 
    {
        this.seekerId = seekerId;
    }

    public Long getSeekerId() 
    {
        return seekerId;
    }
    public void setSeekerPdf(String seekerPdf) 
    {
        this.seekerPdf = seekerPdf;
    }

    public String getSeekerPdf() 
    {
        return seekerPdf;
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
            .append("jobId", getJobId())
            .append("seekerId", getSeekerId())
            .append("seekerPdf", getSeekerPdf())
            .append("cvResult", getCvResult())
            .toString();
    }
}

package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 求职者pdf简历信息管理对象 seeker_pdf_relation
 * 
 * @author ruoyi
 * @date 2024-06-28
 */
public class SeekerPdfRelation extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** seeker的id */
    private Long seekerId;

    /** 上传的简历在upfile表中的id */
    @Excel(name = "上传的简历在upfile表中的id")
    private Long pdfId;

    public void setSeekerId(Long seekerId) 
    {
        this.seekerId = seekerId;
    }

    public Long getSeekerId() 
    {
        return seekerId;
    }
    public void setPdfId(Long pdfId) 
    {
        this.pdfId = pdfId;
    }

    public Long getPdfId() 
    {
        return pdfId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("seekerId", getSeekerId())
            .append("pdfId", getPdfId())
            .toString();
    }
}

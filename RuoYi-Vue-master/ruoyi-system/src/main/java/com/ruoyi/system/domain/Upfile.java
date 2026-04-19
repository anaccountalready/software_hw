package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 用户上传文件管理对象 upfile
 * 
 * @author ruoyi
 * @date 2024-06-28
 */
public class Upfile extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 上传文件的id */
    private Long fileId;

    /** 上传文件的原始名字 */
    @Excel(name = "上传文件的原始名字")
    private String fileName;

    /** 上传文件的大小 */
    @Excel(name = "上传文件的大小")
    private Long fileSize;

    /** 上传文件的流 */
    @Excel(name = "上传文件的流")
    private String file;

    /** 上传文件的类型 */
    @Excel(name = "上传文件的类型")
    private String fileType;

    public void setFileId(Long fileId) 
    {
        this.fileId = fileId;
    }

    public Long getFileId() 
    {
        return fileId;
    }
    public void setFileName(String fileName) 
    {
        this.fileName = fileName;
    }

    public String getFileName() 
    {
        return fileName;
    }
    public void setFileSize(Long fileSize) 
    {
        this.fileSize = fileSize;
    }

    public Long getFileSize() 
    {
        return fileSize;
    }
    public void setFile(String file) 
    {
        this.file = file;
    }

    public String getFile() 
    {
        return file;
    }
    public void setFileType(String fileType) 
    {
        this.fileType = fileType;
    }

    public String getFileType() 
    {
        return fileType;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("fileId", getFileId())
            .append("fileName", getFileName())
            .append("fileSize", getFileSize())
            .append("file", getFile())
            .append("fileType", getFileType())
            .toString();
    }
}

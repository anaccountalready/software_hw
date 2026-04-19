package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.UpfileMapper;
import com.ruoyi.system.domain.Upfile;
import com.ruoyi.system.service.IUpfileService;

/**
 * 用户上传文件管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-06-28
 */
@Service
public class UpfileServiceImpl implements IUpfileService 
{
    @Autowired
    private UpfileMapper upfileMapper;

    /**
     * 查询用户上传文件管理
     * 
     * @param fileId 用户上传文件管理主键
     * @return 用户上传文件管理
     */
    @Override
    public Upfile selectUpfileByFileId(Long fileId)
    {
        return upfileMapper.selectUpfileByFileId(fileId);
    }

    /**
     * 查询用户上传文件管理列表
     * 
     * @param upfile 用户上传文件管理
     * @return 用户上传文件管理
     */
    @Override
    public List<Upfile> selectUpfileList(Upfile upfile)
    {
        return upfileMapper.selectUpfileList(upfile);
    }

    /**
     * 新增用户上传文件管理
     * 
     * @param upfile 用户上传文件管理
     * @return 结果
     */
    @Override
    public int insertUpfile(Upfile upfile)
    {
        return upfileMapper.insertUpfile(upfile);
    }

    /**
     * 修改用户上传文件管理
     * 
     * @param upfile 用户上传文件管理
     * @return 结果
     */
    @Override
    public int updateUpfile(Upfile upfile)
    {
        return upfileMapper.updateUpfile(upfile);
    }

    /**
     * 批量删除用户上传文件管理
     * 
     * @param fileIds 需要删除的用户上传文件管理主键
     * @return 结果
     */
    @Override
    public int deleteUpfileByFileIds(Long[] fileIds)
    {
        return upfileMapper.deleteUpfileByFileIds(fileIds);
    }

    /**
     * 删除用户上传文件管理信息
     * 
     * @param fileId 用户上传文件管理主键
     * @return 结果
     */
    @Override
    public int deleteUpfileByFileId(Long fileId)
    {
        return upfileMapper.deleteUpfileByFileId(fileId);
    }
}

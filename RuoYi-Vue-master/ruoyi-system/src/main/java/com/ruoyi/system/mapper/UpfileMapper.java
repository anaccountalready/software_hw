package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.Upfile;

/**
 * 用户上传文件管理Mapper接口
 * com.ruoyi.system.mapper.UpfileMapper.selectUpfileByFileId
 * @author ruoyi
 * @date 2024-06-28
 */
public interface UpfileMapper 
{
    /**
     * 查询用户上传文件管理
     * 
     * @param fileId 用户上传文件管理主键
     * @return 用户上传文件管理
     */
    public Upfile selectUpfileByFileId(Long fileId);

    /**
     * 查询用户上传文件管理列表
     * 
     * @param upfile 用户上传文件管理
     * @return 用户上传文件管理集合
     */
    public List<Upfile> selectUpfileList(Upfile upfile);

    /**
     * 新增用户上传文件管理
     * 
     * @param upfile 用户上传文件管理
     * @return 结果
     */
    public int insertUpfile(Upfile upfile);

    /**
     * 修改用户上传文件管理
     * 
     * @param upfile 用户上传文件管理
     * @return 结果
     */
    public int updateUpfile(Upfile upfile);

    /**
     * 删除用户上传文件管理
     * 
     * @param fileId 用户上传文件管理主键
     * @return 结果
     */
    public int deleteUpfileByFileId(Long fileId);

    /**
     * 批量删除用户上传文件管理
     * 
     * @param fileIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUpfileByFileIds(Long[] fileIds);
}

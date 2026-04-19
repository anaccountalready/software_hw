package com.ruoyi.system.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.system.domain.BlogDetails;

/**
 * 文章管理Service接口
 * 
 * @author ruoyi
 * @date 2024-06-22
 */
public interface IBlogDetailsService 
{
    /**
     *查询所有文章
     */

    public List<BlogDetails> selectBlogAll();
    /*
   查询分页文章
    */
    public List<BlogDetails> selectBlogAllfromto(Map map);
    /**
     * 根据关键字搜索文章
     */
    public List<BlogDetails> selectBlogDetailsByKeyword(Map map);
    /**
     * 查询文章管理
     * 
     * @param blogId 文章管理主键
     * @return 文章管理
     */
    public BlogDetails selectBlogDetailsByBlogId(Long blogId);

    /**
     * 查询文章管理列表
     * 
     * @param blogDetails 文章管理
     * @return 文章管理集合
     */
    public List<BlogDetails> selectBlogDetailsList(BlogDetails blogDetails);

    /**
     * 新增文章管理
     * 
     * @param blogDetails 文章管理
     * @return 结果
     */
    public int insertBlogDetails(BlogDetails blogDetails);

    /**
     * 修改文章管理
     * 
     * @param blogDetails 文章管理
     * @return 结果
     */
    public int updateBlogDetails(BlogDetails blogDetails);

    /**
     * 批量删除文章管理
     * 
     * @param blogIds 需要删除的文章管理主键集合
     * @return 结果
     */
    public int deleteBlogDetailsByBlogIds(Long[] blogIds);

    /**
     * 删除文章管理信息
     * 
     * @param blogId 文章管理主键
     * @return 结果
     */
    public int deleteBlogDetailsByBlogId(Long blogId);
}

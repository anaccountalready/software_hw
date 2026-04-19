package com.ruoyi.system.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BlogDetailsMapper;
import com.ruoyi.system.domain.BlogDetails;
import com.ruoyi.system.service.IBlogDetailsService;

/**
 * 文章管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-06-22
 */
@Service
public class BlogDetailsServiceImpl implements IBlogDetailsService 
{
    @Autowired
    private BlogDetailsMapper blogDetailsMapper;

    /**
     *查询所有文章
     */
    @Override
    public List<BlogDetails> selectBlogAll(){
        return blogDetailsMapper.selectBlogAll();
    }
    /*
   查询分页文章
    */
    public List<BlogDetails> selectBlogAllfromto(Map map){
        return blogDetailsMapper.selectBlogAllfromto(map);
    }
    /**
     * 根据关键字搜索文章
     */
    public List<BlogDetails> selectBlogDetailsByKeyword(Map map){
        return blogDetailsMapper.selectBlogDetailsByKeyword(map);
    }
    /**
     * 查询文章管理
     * 
     * @param blogId 文章管理主键
     * @return 文章管理
     */
    @Override
    public BlogDetails selectBlogDetailsByBlogId(Long blogId)
    {
        return blogDetailsMapper.selectBlogDetailsByBlogId(blogId);
    }

    /**
     * 查询文章管理列表
     * 
     * @param blogDetails 文章管理
     * @return 文章管理
     */
    @Override
    public List<BlogDetails> selectBlogDetailsList(BlogDetails blogDetails)
    {
        return blogDetailsMapper.selectBlogDetailsList(blogDetails);
    }

    /**
     * 新增文章管理
     * 
     * @param blogDetails 文章管理
     * @return 结果
     */
    @Override
    public int insertBlogDetails(BlogDetails blogDetails)
    {
        return blogDetailsMapper.insertBlogDetails(blogDetails);
    }

    /**
     * 修改文章管理
     * 
     * @param blogDetails 文章管理
     * @return 结果
     */
    @Override
    public int updateBlogDetails(BlogDetails blogDetails)
    {
        return blogDetailsMapper.updateBlogDetails(blogDetails);
    }

    /**
     * 批量删除文章管理
     * 
     * @param blogIds 需要删除的文章管理主键
     * @return 结果
     */
    @Override
    public int deleteBlogDetailsByBlogIds(Long[] blogIds)
    {
        return blogDetailsMapper.deleteBlogDetailsByBlogIds(blogIds);
    }

    /**
     * 删除文章管理信息
     * 
     * @param blogId 文章管理主键
     * @return 结果
     */
    @Override
    public int deleteBlogDetailsByBlogId(Long blogId)
    {
        return blogDetailsMapper.deleteBlogDetailsByBlogId(blogId);
    }
}

package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.HotWord;

/**
 * 热词统计Mapper接口
 * 
 * @author ruoyi
 * @date 2024-06-27
 */
public interface HotWordMapper 
{
    /**
     * 查询热词统计
     * 
     * @param hotId 热词统计主键
     * @return 热词统计
     */
    public HotWord selectHotWordByHotId(Long hotId);

    /**
     * 查询热词统计列表
     * 
     * @param hotWord 热词统计
     * @return 热词统计集合
     */
    public List<HotWord> selectHotWordList(HotWord hotWord);

    /**
     * 新增热词统计
     * 
     * @param hotWord 热词统计
     * @return 结果
     */
    public int insertHotWord(HotWord hotWord);

    /**
     * 修改热词统计
     * 
     * @param hotWord 热词统计
     * @return 结果
     */
    public int updateHotWord(HotWord hotWord);

    /**
     * 删除热词统计
     * 
     * @param hotId 热词统计主键
     * @return 结果
     */
    public int deleteHotWordByHotId(Long hotId);

    /**
     * 批量删除热词统计
     * 
     * @param hotIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHotWordByHotIds(Long[] hotIds);


        /**
     * 查询最热热词
     * 
     * @return 热词统计集合
     */
    public List<HotWord> selectTopHotWords(int limit);
}

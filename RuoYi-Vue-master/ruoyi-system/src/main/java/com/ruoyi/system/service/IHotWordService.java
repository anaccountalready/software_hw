package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.HotWord;

/**
 * 热词统计Service接口
 * 
 * @author ruoyi
 * @date 2024-06-27
 */
public interface IHotWordService 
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
     * 统计热词最高的4个
     * 
     * @param hotWord 热词统计
     */
    public List<HotWord> selectTopHotWords(int limit);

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
     * 批量删除热词统计
     * 
     * @param hotIds 需要删除的热词统计主键集合
     * @return 结果
     */
    public int deleteHotWordByHotIds(Long[] hotIds);

    /**
     * 删除热词统计信息
     * 
     * @param hotId 热词统计主键
     * @return 结果
     */
    public int deleteHotWordByHotId(Long hotId);
}

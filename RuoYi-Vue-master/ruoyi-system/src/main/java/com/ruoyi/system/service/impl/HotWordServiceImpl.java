package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.HotWordMapper;
import com.ruoyi.system.domain.HotWord;
import com.ruoyi.system.service.IHotWordService;

/**
 * 热词统计Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-06-27
 */
@Service
public class HotWordServiceImpl implements IHotWordService 
{
    @Autowired
    private HotWordMapper hotWordMapper;

    /**
     * 查询热词统计
     * 
     * @param hotId 热词统计主键
     * @return 热词统计
     */
    @Override
    public HotWord selectHotWordByHotId(Long hotId)
    {
        return hotWordMapper.selectHotWordByHotId(hotId);
    }

    /**
     * 查询热词统计列表
     * 
     * @param hotWord 热词统计
     * @return 热词统计
     */
    @Override
    public List<HotWord> selectHotWordList(HotWord hotWord)
    {
        return hotWordMapper.selectHotWordList(hotWord);
    }

        /**
     * 统计热词最高的4个
     * 
     * @param hotWord 热词统计
     */
    @Override
    public List<HotWord> selectTopHotWords(int limit)
    {
        return hotWordMapper.selectTopHotWords(limit);
    }

    /**
     * 新增热词统计
     * 
     * @param hotWord 热词统计
     * @return 结果
     */
    @Override
    public int insertHotWord(HotWord hotWord)
    {
        return hotWordMapper.insertHotWord(hotWord);
    }

    /**
     * 修改热词统计
     * 
     * @param hotWord 热词统计
     * @return 结果
     */
    @Override
    public int updateHotWord(HotWord hotWord)
    {
        return hotWordMapper.updateHotWord(hotWord);
    }

    /**
     * 批量删除热词统计
     * 
     * @param hotIds 需要删除的热词统计主键
     * @return 结果
     */
    @Override
    public int deleteHotWordByHotIds(Long[] hotIds)
    {
        return hotWordMapper.deleteHotWordByHotIds(hotIds);
    }

    /**
     * 删除热词统计信息
     * 
     * @param hotId 热词统计主键
     * @return 结果
     */
    @Override
    public int deleteHotWordByHotId(Long hotId)
    {
        return hotWordMapper.deleteHotWordByHotId(hotId);
    }
}

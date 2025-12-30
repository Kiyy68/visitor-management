package com.ruoyi.system.service.impl;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.system.domain.SysVisitRecord;
import com.ruoyi.system.mapper.SysVisitRecordMapper;
import com.ruoyi.system.service.ISysVisitRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 访客进出记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-12-29
 */
@Service
public class SysVisitRecordServiceImpl implements ISysVisitRecordService 
{
    @Autowired
    private SysVisitRecordMapper sysVisitRecordMapper;

    /**
     * 查询访客进出记录
     * 
     * @param recordId 访客进出记录主键
     * @return 访客进出记录
     */
    @Override
    public SysVisitRecord selectSysVisitRecordByRecordId(Long recordId)
    {
        return sysVisitRecordMapper.selectSysVisitRecordByRecordId(recordId);
    }

    /**
     * 查询访客进出记录列表
     * 
     * @param sysVisitRecord 访客进出记录
     * @return 访客进出记录
     */
    @Override
    public List<SysVisitRecord> selectSysVisitRecordList(SysVisitRecord sysVisitRecord)
    {
        return sysVisitRecordMapper.selectSysVisitRecordList(sysVisitRecord);
    }

    /**
     * 新增访客进出记录
     * 
     * @param sysVisitRecord 访客进出记录
     * @return 结果
     */
    @Override
    public int insertSysVisitRecord(SysVisitRecord sysVisitRecord)
    {
        sysVisitRecord.setCreateTime(DateUtils.getNowDate());
        return sysVisitRecordMapper.insertSysVisitRecord(sysVisitRecord);
    }

    /**
     * 修改访客进出记录
     * 
     * @param sysVisitRecord 访客进出记录
     * @return 结果
     */
    @Override
    public int updateSysVisitRecord(SysVisitRecord sysVisitRecord)
    {
        sysVisitRecord.setUpdateTime(DateUtils.getNowDate());
        return sysVisitRecordMapper.updateSysVisitRecord(sysVisitRecord);
    }

    /**
     * 批量删除访客进出记录
     * 
     * @param recordIds 需要删除的访客进出记录主键
     * @return 结果
     */
    @Override
    public int deleteSysVisitRecordByRecordIds(Long[] recordIds)
    {
        return sysVisitRecordMapper.deleteSysVisitRecordByRecordIds(recordIds);
    }

    /**
     * 删除访客进出记录信息
     * 
     * @param recordId 访客进出记录主键
     * @return 结果
     */
    @Override
    public int deleteSysVisitRecordByRecordId(Long recordId)
    {
        return sysVisitRecordMapper.deleteSysVisitRecordByRecordId(recordId);
    }
    @Override
    public int checkoutVisitRecord(SysVisitRecord sysVisitRecord) {
        // 1. 设置离场时间为当前时间
        sysVisitRecord.setCheckOutTime(DateUtils.getNowDate());
        // 2. 设置状态为 "1" (假设字典中 1 代表已离开)
        sysVisitRecord.setStatus("1");
        // 3. 调用现有的更新方法保存到数据库
        return sysVisitRecordMapper.updateSysVisitRecord(sysVisitRecord);
    }
}

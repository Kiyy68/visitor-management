package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.SysVisitRecord;

/**
 * 访客进出记录Mapper接口
 * 
 * @author ruoyi
 * @date 2025-12-29
 */
public interface SysVisitRecordMapper 
{
    /**
     * 查询访客进出记录
     * 
     * @param recordId 访客进出记录主键
     * @return 访客进出记录
     */
    public SysVisitRecord selectSysVisitRecordByRecordId(Long recordId);

    /**
     * 查询访客进出记录列表
     * 
     * @param sysVisitRecord 访客进出记录
     * @return 访客进出记录集合
     */
    public List<SysVisitRecord> selectSysVisitRecordList(SysVisitRecord sysVisitRecord);

    /**
     * 新增访客进出记录
     * 
     * @param sysVisitRecord 访客进出记录
     * @return 结果
     */
    public int insertSysVisitRecord(SysVisitRecord sysVisitRecord);

    /**
     * 修改访客进出记录
     * 
     * @param sysVisitRecord 访客进出记录
     * @return 结果
     */
    public int updateSysVisitRecord(SysVisitRecord sysVisitRecord);

    /**
     * 删除访客进出记录
     * 
     * @param recordId 访客进出记录主键
     * @return 结果
     */
    public int deleteSysVisitRecordByRecordId(Long recordId);

    /**
     * 批量删除访客进出记录
     * 
     * @param recordIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysVisitRecordByRecordIds(Long[] recordIds);
}

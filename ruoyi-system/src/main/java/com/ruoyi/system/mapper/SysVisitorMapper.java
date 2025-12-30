package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.SysVisitor;

import java.util.List;

/**
 * 访客管理Mapper接口
 * 
 * @author ruoyi
 * @date 2025-12-29
 */
public interface SysVisitorMapper 
{
    /**
     * 查询访客管理
     * 
     * @param visitorId 访客管理主键
     * @return 访客管理
     */
    public SysVisitor selectSysVisitorByVisitorId(Long visitorId);

    /**
     * 查询访客管理列表
     * 
     * @param sysVisitor 访客管理
     * @return 访客管理集合
     */
    public List<SysVisitor> selectSysVisitorList(SysVisitor sysVisitor);

    /**
     * 新增访客管理
     * 
     * @param sysVisitor 访客管理
     * @return 结果
     */
    public int insertSysVisitor(SysVisitor sysVisitor);

    /**
     * 修改访客管理
     * 
     * @param sysVisitor 访客管理
     * @return 结果
     */
    public int updateSysVisitor(SysVisitor sysVisitor);

    /**
     * 删除访客管理
     * 
     * @param visitorId 访客管理主键
     * @return 结果
     */
    public int deleteSysVisitorByVisitorId(Long visitorId);

    /**
     * 批量删除访客管理
     * 
     * @param visitorIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysVisitorByVisitorIds(Long[] visitorIds);

    /**
     * 根据手机号查询访客
     * @param phone 手机号
     * @return 访客信息
     */
    public SysVisitor selectVisitorByPhone(String phone);
}

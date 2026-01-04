package com.ruoyi.system.service;

import com.ruoyi.system.domain.SysVisitor;

import java.util.List;

/**
 * 访客管理Service接口
 * 
 * @author ruoyi
 * @date 2025-12-29
 */
public interface ISysVisitorService 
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
     * 批量删除访客管理
     * 
     * @param visitorIds 需要删除的访客管理主键集合
     * @return 结果
     */
    public int deleteSysVisitorByVisitorIds(Long[] visitorIds);

    /**
     * 删除访客管理信息
     * 
     * @param visitorId 访客管理主键
     * @return 结果
     */
    public int deleteSysVisitorByVisitorId(Long visitorId);

    public SysVisitor selectVisitorByPhone(String phone);
}

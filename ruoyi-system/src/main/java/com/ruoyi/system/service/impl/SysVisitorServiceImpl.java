package com.ruoyi.system.service.impl;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.system.domain.SysVisitor;
import com.ruoyi.system.mapper.SysVisitorMapper;
import com.ruoyi.system.service.ISysVisitorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 访客管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-12-29
 */
@Service
public class SysVisitorServiceImpl implements ISysVisitorService 
{
    @Autowired
    private SysVisitorMapper sysVisitorMapper;

    /**
     * 查询访客管理
     * 
     * @param visitorId 访客管理主键
     * @return 访客管理
     */
    @Override
    public SysVisitor selectSysVisitorByVisitorId(Long visitorId)
    {
        return sysVisitorMapper.selectSysVisitorByVisitorId(visitorId);
    }

    /**
     * 查询访客管理列表
     * 
     * @param sysVisitor 访客管理
     * @return 访客管理
     */
    @Override
    public List<SysVisitor> selectSysVisitorList(SysVisitor sysVisitor)
    {
        return sysVisitorMapper.selectSysVisitorList(sysVisitor);
    }

    /**
     * 新增访客管理
     * 
     * @param sysVisitor 访客管理
     * @return 结果
     */
    @Override
    public int insertSysVisitor(SysVisitor sysVisitor)
    {
        sysVisitor.setCreateTime(DateUtils.getNowDate());
        return sysVisitorMapper.insertSysVisitor(sysVisitor);
    }

    /**
     * 修改访客管理
     * 
     * @param sysVisitor 访客管理
     * @return 结果
     */
    @Override
    public int updateSysVisitor(SysVisitor sysVisitor)
    {
        sysVisitor.setUpdateTime(DateUtils.getNowDate());
        return sysVisitorMapper.updateSysVisitor(sysVisitor);
    }

    /**
     * 批量删除访客管理
     * 
     * @param visitorIds 需要删除的访客管理主键
     * @return 结果
     */
    @Override
    public int deleteSysVisitorByVisitorIds(Long[] visitorIds)
    {
        return sysVisitorMapper.deleteSysVisitorByVisitorIds(visitorIds);
    }

    /**
     * 删除访客管理信息
     * 
     * @param visitorId 访客管理主键
     * @return 结果
     */
    @Override
    public int deleteSysVisitorByVisitorId(Long visitorId)
    {
        return sysVisitorMapper.deleteSysVisitorByVisitorId(visitorId);
    }

    @Override
    public SysVisitor selectVisitorByPhone(String phone) {
        return sysVisitorMapper.selectVisitorByPhone(phone);
    }
}

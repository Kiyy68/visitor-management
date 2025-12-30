package com.ruoyi.web.controller.system;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.SysVisitRecord;
import com.ruoyi.system.service.ISysVisitRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 访客进出记录Controller
 * 
 * @author ruoyi
 * @date 2025-12-29
 */
@RestController
@RequestMapping("/visitor/record")
public class SysVisitRecordController extends BaseController
{
    @Autowired
    private ISysVisitRecordService sysVisitRecordService;

    /**
     * 查询访客进出记录列表
     */
    @PreAuthorize("@ss.hasPermi('visitor:record:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysVisitRecord sysVisitRecord)
    {
        startPage();
        List<SysVisitRecord> list = sysVisitRecordService.selectSysVisitRecordList(sysVisitRecord);
        return getDataTable(list);
    }

    /**
     * 导出访客进出记录列表
     */
    @PreAuthorize("@ss.hasPermi('visitor:record:export')")
    @Log(title = "访客进出记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysVisitRecord sysVisitRecord)
    {
        List<SysVisitRecord> list = sysVisitRecordService.selectSysVisitRecordList(sysVisitRecord);
        ExcelUtil<SysVisitRecord> util = new ExcelUtil<SysVisitRecord>(SysVisitRecord.class);
        util.exportExcel(response, list, "访客进出记录数据");
    }

    /**
     * 获取访客进出记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('visitor:record:query')")
    @GetMapping(value = "/{recordId}")
    public AjaxResult getInfo(@PathVariable("recordId") Long recordId)
    {
        return success(sysVisitRecordService.selectSysVisitRecordByRecordId(recordId));
    }

    /**
     * 新增访客进出记录
     */
    @PreAuthorize("@ss.hasPermi('visitor:record:add')")
    @Log(title = "访客进出记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysVisitRecord sysVisitRecord)
    {
        return toAjax(sysVisitRecordService.insertSysVisitRecord(sysVisitRecord));
    }

    /**
     * 修改访客进出记录
     */
    @PreAuthorize("@ss.hasPermi('visitor:record:edit')")
    @Log(title = "访客进出记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysVisitRecord sysVisitRecord)
    {
        return toAjax(sysVisitRecordService.updateSysVisitRecord(sysVisitRecord));
    }

    /**
     * 删除访客进出记录
     */
    @PreAuthorize("@ss.hasPermi('visitor:record:remove')")
    @Log(title = "访客进出记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{recordIds}")
    public AjaxResult remove(@PathVariable Long[] recordIds)
    {
        return toAjax(sysVisitRecordService.deleteSysVisitRecordByRecordIds(recordIds));
    }
    /**
     * 访客签退
     */
// @PreAuthorize("@ss.hasPermi('system:record:edit')") // 如果你有权限控制需求，取消注释
    @PutMapping("/checkout")
    public AjaxResult checkout(@RequestBody SysVisitRecord sysVisitRecord) {
        return toAjax(sysVisitRecordService.checkoutVisitRecord(sysVisitRecord));
    }

    /**
     * 获取首页看板统计数据
     */
    @GetMapping("/stats")
    public AjaxResult stats()
    {
        return sysVisitRecordService.getDashboardStats();
    }
}

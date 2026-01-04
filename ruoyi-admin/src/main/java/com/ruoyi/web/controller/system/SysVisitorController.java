package com.ruoyi.web.controller.system;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.SysVisitor;
import com.ruoyi.system.service.ISysVisitorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 访客管理Controller
 * 
 * @author ruoyi
 * @date 2025-12-29
 */
@RestController
@RequestMapping("/visitor/visitor")
public class SysVisitorController extends BaseController
{
    @Autowired
    private ISysVisitorService sysVisitorService;

    /**
     * 查询访客管理列表
     */
    @PreAuthorize("@ss.hasPermi('visitor:visitor:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysVisitor sysVisitor)
    {
        startPage();
        List<SysVisitor> list = sysVisitorService.selectSysVisitorList(sysVisitor);
        return getDataTable(list);
    }

    /**
     * 导出访客管理列表
     */
    @PreAuthorize("@ss.hasPermi('visitor:visitor:export')")
    @Log(title = "访客管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysVisitor sysVisitor)
    {
        List<SysVisitor> list = sysVisitorService.selectSysVisitorList(sysVisitor);
        ExcelUtil<SysVisitor> util = new ExcelUtil<SysVisitor>(SysVisitor.class);
        util.exportExcel(response, list, "访客管理数据");
    }

    /**
     * 获取访客管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('visitor:visitor:query')")
    @GetMapping(value = "/{visitorId}")
    public AjaxResult getInfo(@PathVariable("visitorId") Long visitorId)
    {
        return success(sysVisitorService.selectSysVisitorByVisitorId(visitorId));
    }

    /**
     * 新增访客管理
     */
    @PreAuthorize("@ss.hasPermi('visitor:visitor:add')")
    @Log(title = "访客管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysVisitor sysVisitor)
    {
        sysVisitorService.insertSysVisitor(sysVisitor);
        return success(sysVisitor); // 这样前端就能拿到带有 visitorId 的完整对象了
    }

    /**
     * 修改访客管理
     */
    @PreAuthorize("@ss.hasPermi('visitor:visitor:edit')")
    @Log(title = "访客管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysVisitor sysVisitor)
    {
        return toAjax(sysVisitorService.updateSysVisitor(sysVisitor));
    }

    /**
     * 删除访客管理
     */
    @PreAuthorize("@ss.hasPermi('visitor:visitor:remove')")
    @Log(title = "访客管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{visitorIds}")
    public AjaxResult remove(@PathVariable Long[] visitorIds)
    {
        return toAjax(sysVisitorService.deleteSysVisitorByVisitorIds(visitorIds));
    }

    /**
     * 根据手机号获取访客详细信息
     */
    @GetMapping(value = "/phone/{phone}")
    public AjaxResult getByPhone(@PathVariable("phone") String phone)
    {
        return success(sysVisitorService.selectVisitorByPhone(phone));
    }
}

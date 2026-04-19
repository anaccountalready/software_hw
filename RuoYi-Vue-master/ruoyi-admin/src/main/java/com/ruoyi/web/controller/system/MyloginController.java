package com.ruoyi.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.Mylogin;
import com.ruoyi.system.service.IMyloginService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 系统访问记录Controller
 * 
 * @author ruoyi
 * @date 2024-05-25
 */
@RestController
@RequestMapping("/system/mylogin")
public class MyloginController extends BaseController
{
    @Autowired
    private IMyloginService myloginService;

    /**
     * 查询系统访问记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:mylogin:list')")
    @GetMapping("/list")
    public TableDataInfo list(Mylogin mylogin)
    {
        startPage();
        List<Mylogin> list = myloginService.selectMyloginList(mylogin);
        return getDataTable(list);
    }

    /**
     * 导出系统访问记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:mylogin:export')")

    @PostMapping("/export")
    public void export(HttpServletResponse response, Mylogin mylogin)
    {
        List<Mylogin> list = myloginService.selectMyloginList(mylogin);
        ExcelUtil<Mylogin> util = new ExcelUtil<Mylogin>(Mylogin.class);
        util.exportExcel(response, list, "系统访问记录数据");
    }

    /**
     * 获取系统访问记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:mylogin:query')")
    @GetMapping(value = "/{infoId}")
    public AjaxResult getInfo(@PathVariable("infoId") Long infoId)
    {
        return success(myloginService.selectMyloginByInfoId(infoId));
    }

    /**
     * 新增系统访问记录
     */
    @PreAuthorize("@ss.hasPermi('system:mylogin:add')")

    @PostMapping
    public AjaxResult add(@RequestBody Mylogin mylogin)
    {
        return toAjax(myloginService.insertMylogin(mylogin));
    }

    /**
     * 修改系统访问记录
     */
    @PreAuthorize("@ss.hasPermi('system:mylogin:edit')")

    @PutMapping
    public AjaxResult edit(@RequestBody Mylogin mylogin)
    {
        return toAjax(myloginService.updateMylogin(mylogin));
    }

    /**
     * 删除系统访问记录
     */
    @PreAuthorize("@ss.hasPermi('system:mylogin:remove')")

	@DeleteMapping("/{infoIds}")
    public AjaxResult remove(@PathVariable Long[] infoIds)
    {
        return toAjax(myloginService.deleteMyloginByInfoIds(infoIds));
    }
}

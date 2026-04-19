package com.ruoyi.web.controller.system;
import java.io.IOException;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.framework.web.domain.server.Sys;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.Hr;
import com.ruoyi.system.service.IHrService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * HR信息管理Controller
 * 
 * @author ruoyi
 * @date 2024-05-21
 */

@RequestMapping("/system/hr")
@RestController
public class HrController extends BaseController
{
    @Autowired
    private IHrService hrService;

    /**
     * 查询HR信息管理列表
     */

    @GetMapping("/list")
    public TableDataInfo list(Hr hr)
    {
        System.out.println("到达list");
        startPage();
        List<Hr> list = hrService.selectHrList(hr);
        return getDataTable(list);
    }

    /**
     * 导出HR信息管理列表
     */


    @PostMapping("/export")
    public void export(HttpServletResponse response, Hr hr)
    {
        List<Hr> list = hrService.selectHrList(hr);
        ExcelUtil<Hr> util = new ExcelUtil<Hr>(Hr.class);
        util.exportExcel(response, list, "HR信息管理数据");
    }

    /**
     * 获取HR信息管理详细信息
     */

    @GetMapping(value = "/{hrId}")
    public AjaxResult getInfo(@PathVariable("hrId") Long hrId)
    {
        return success(hrService.selectHrByHrId(hrId));
    }

    /**
     * 新增HR信息管理
     */


    @PostMapping
    public AjaxResult add(@RequestBody Hr hr)
    {
        return toAjax(hrService.insertHr(hr));
    }

    /**
     * 修改HR信息管理
     */


    @PutMapping
    public AjaxResult edit(@RequestBody Hr hr)
    {
        return toAjax(hrService.updateHr(hr));
    }

    /**
     * 删除HR信息管理
     */


	@DeleteMapping("/{hrIds}")
    public AjaxResult remove(@PathVariable Long[] hrIds)
    {
        return toAjax(hrService.deleteHrByHrIds(hrIds));
    }
}

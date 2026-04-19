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
import com.ruoyi.system.domain.UpdateCompany;
import com.ruoyi.system.service.IUpdateCompanyService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 更新公司信息管理Controller
 * 
 * @author zyq
 * @date 2024-05-26
 */
@RestController
@RequestMapping("/system/update_company")
public class UpdateCompanyController extends BaseController
{
    @Autowired
    private IUpdateCompanyService updateCompanyService;

    /**
     * 查询更新公司信息管理列表
     */
    @PreAuthorize("@ss.hasPermi('system:update_company:list')")
    @GetMapping("/list")
    public TableDataInfo list(UpdateCompany updateCompany)
    {
        startPage();
        List<UpdateCompany> list = updateCompanyService.selectUpdateCompanyList(updateCompany);
        return getDataTable(list);
    }

    /**
     * 导出更新公司信息管理列表
     */
    @PreAuthorize("@ss.hasPermi('system:update_company:export')")

    @PostMapping("/export")
    public void export(HttpServletResponse response, UpdateCompany updateCompany)
    {
        List<UpdateCompany> list = updateCompanyService.selectUpdateCompanyList(updateCompany);
        ExcelUtil<UpdateCompany> util = new ExcelUtil<UpdateCompany>(UpdateCompany.class);
        util.exportExcel(response, list, "更新公司信息管理数据");
    }

    /**
     * 获取更新公司信息管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:update_company:query')")
    @GetMapping(value = "/{updateId}")
    public AjaxResult getInfo(@PathVariable("updateId") Long updateId)
    {
        return success(updateCompanyService.selectUpdateCompanyByUpdateId(updateId));
    }

    /**
     * 新增更新公司信息管理
     */
    @PreAuthorize("@ss.hasPermi('system:update_company:add')")

    @PostMapping
    public AjaxResult add(@RequestBody UpdateCompany updateCompany)
    {
        return toAjax(updateCompanyService.insertUpdateCompany(updateCompany));
    }

    /**
     * 修改更新公司信息管理
     */
    @PreAuthorize("@ss.hasPermi('system:update_company:edit')")

    @PutMapping
    public AjaxResult edit(@RequestBody UpdateCompany updateCompany)
    {
        return toAjax(updateCompanyService.updateUpdateCompany(updateCompany));
    }

    /**
     * 删除更新公司信息管理
     */
    @PreAuthorize("@ss.hasPermi('system:update_company:remove')")

	@DeleteMapping("/{updateIds}")
    public AjaxResult remove(@PathVariable Long[] updateIds)
    {
        return toAjax(updateCompanyService.deleteUpdateCompanyByUpdateIds(updateIds));
    }
}

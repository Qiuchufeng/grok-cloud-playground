package com.xiaofeng.web.controller.master;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.xiaofeng.common.annotation.Log;
import com.xiaofeng.common.core.controller.BaseController;
import com.xiaofeng.common.core.domain.AjaxResult;
import com.xiaofeng.common.core.page.TableDataInfo;
import com.xiaofeng.common.enums.BusinessType;
import com.xiaofeng.common.utils.poi.ExcelUtil;
import com.xiaofeng.system.domain.SysBlacklist;
import com.xiaofeng.system.service.ISysBlacklistService;

/**
 * 黑名单信息操作处理
 * 
 * @author xiaofeng
 */
@RestController
@RequestMapping("/master/blacklist")
public class BlacklistController extends BaseController
{
    @Autowired
    private ISysBlacklistService blacklistService;

    /**
     * 获取黑名单列表
     */
    @PreAuthorize("@ss.hasPermi('master:blacklist:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysBlacklist blacklist)
    {
        startPage();
        List<SysBlacklist> list = blacklistService.selectBlacklistList(blacklist);
        return getDataTable(list);
    }

    @Log(title = "黑名单管理", businessType = BusinessType.EXPORT)
    @PreAuthorize("@ss.hasPermi('master:blacklist:export')")
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysBlacklist blacklist)
    {
        List<SysBlacklist> list = blacklistService.selectBlacklistList(blacklist);
        ExcelUtil<SysBlacklist> util = new ExcelUtil<SysBlacklist>(SysBlacklist.class);
        util.exportExcel(response, list, "黑名单数据");
    }

    /**
     * 根据黑名单编号获取详细信息
     */
    @PreAuthorize("@ss.hasPermi('master:blacklist:query')")
    @GetMapping(value = "/{blacklistId}")
    public AjaxResult getInfo(@PathVariable Long blacklistId)
    {
        return success(blacklistService.selectBlacklistById(blacklistId));
    }

    /**
     * 新增黑名单
     */
    @PreAuthorize("@ss.hasPermi('master:blacklist:add')")
    @Log(title = "黑名单管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody SysBlacklist blacklist)
    {
        blacklist.setCreateBy(getUsername());
        return toAjax(blacklistService.insertBlacklist(blacklist));
    }

    /**
     * 删除黑名单
     */
    @PreAuthorize("@ss.hasPermi('master:blacklist:remove')")
    @Log(title = "黑名单管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{blacklistIds}")
    public AjaxResult remove(@PathVariable Long[] blacklistIds)
    {
        return toAjax(blacklistService.deleteBlacklistByIds(blacklistIds));
    }
}

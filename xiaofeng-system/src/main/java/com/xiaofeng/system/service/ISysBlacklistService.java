package com.xiaofeng.system.service;

import java.util.List;
import com.xiaofeng.system.domain.SysBlacklist;

/**
 * 黑名单 服务层
 * 
 * @author xiaofeng
 */
public interface ISysBlacklistService
{
    /**
     * 查询黑名单信息集合
     * 
     * @param blacklist 黑名单信息
     * @return 黑名单列表
     */
    public List<SysBlacklist> selectBlacklistList(SysBlacklist blacklist);

    /**
     * 通过黑名单ID查询黑名单信息
     * 
     * @param blacklistId 黑名单ID
     * @return 黑名单信息
     */
    public SysBlacklist selectBlacklistById(Long blacklistId);

    /**
     * 新增保存黑名单信息
     * 
     * @param blacklist 黑名单信息
     * @return 结果
     */
    public int insertBlacklist(SysBlacklist blacklist);

    /**
     * 批量删除黑名单信息
     * 
     * @param blacklistIds 需要删除的黑名单ID
     * @return 结果
     */
    public int deleteBlacklistByIds(Long[] blacklistIds);
}

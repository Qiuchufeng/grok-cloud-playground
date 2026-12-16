package com.xiaofeng.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.xiaofeng.common.constant.UserConstants;
import com.xiaofeng.common.core.domain.entity.SysUser;
import com.xiaofeng.common.exception.ServiceException;
import com.xiaofeng.common.utils.StringUtils;
import com.xiaofeng.system.domain.SysBlacklist;
import com.xiaofeng.system.mapper.SysBlacklistMapper;
import com.xiaofeng.system.mapper.SysUserMapper;
import com.xiaofeng.system.service.ISysBlacklistService;

/**
 * 黑名单 服务层处理
 * 
 * @author xiaofeng
 */
@Service
public class SysBlacklistServiceImpl implements ISysBlacklistService
{
    @Autowired
    private SysBlacklistMapper blacklistMapper;

    @Autowired
    private SysUserMapper userMapper;

    /**
     * 查询黑名单信息集合
     * 
     * @param blacklist 黑名单信息
     * @return 黑名单信息集合
     */
    @Override
    public List<SysBlacklist> selectBlacklistList(SysBlacklist blacklist)
    {
        return blacklistMapper.selectBlacklistList(blacklist);
    }

    /**
     * 通过黑名单ID查询黑名单信息
     * 
     * @param blacklistId 黑名单ID
     * @return 黑名单信息
     */
    @Override
    public SysBlacklist selectBlacklistById(Long blacklistId)
    {
        return blacklistMapper.selectBlacklistById(blacklistId);
    }

    /**
     * 新增保存黑名单信息
     * 
     * @param blacklist 黑名单信息
     * @return 结果
     */
    @Override
    public int insertBlacklist(SysBlacklist blacklist)
    {
        blacklist.setListType(SysBlacklist.LIST_TYPE_BLACK);
        blacklist.setEmployeeNo(StringUtils.trim(blacklist.getEmployeeNo()));
        SysUser user = userMapper.selectUserByEmployeeNo(blacklist.getEmployeeNo());
        if (StringUtils.isNull(user))
        {
            throw new ServiceException("新增黑名单'" + blacklist.getEmployeeNo() + "'失败，工号不存在");
        }
        if ("2".equals(user.getDelFlag()))
        {
            throw new ServiceException("新增黑名单'" + blacklist.getEmployeeNo() + "'失败，该用户已删除");
        }
        if (UserConstants.USER_DISABLE.equals(user.getStatus()))
        {
            throw new ServiceException("新增黑名单'" + blacklist.getEmployeeNo() + "'失败，该用户已停用");
        }
        SysBlacklist exist = blacklistMapper.checkEmployeeNoUnique(blacklist.getEmployeeNo());
        if (StringUtils.isNotNull(exist))
        {
            throw new ServiceException("新增黑名单'" + blacklist.getEmployeeNo() + "'失败，工号已存在");
        }
        return blacklistMapper.insertBlacklist(blacklist);
    }

    /**
     * 批量删除黑名单信息
     * 
     * @param blacklistIds 需要删除的黑名单ID
     * @return 结果
     */
    @Override
    public int deleteBlacklistByIds(Long[] blacklistIds)
    {
        return blacklistMapper.deleteBlacklistByIds(blacklistIds);
    }
}

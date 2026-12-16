package com.xiaofeng.system.domain;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.xiaofeng.common.annotation.Excel;
import com.xiaofeng.common.core.domain.BaseEntity;

/**
 * 黑名单表 sys_blacklist
 * 
 * @author xiaofeng
 */
public class SysBlacklist extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 名单类型：黑名单 */
    public static final String LIST_TYPE_BLACK = "1";

    /** 黑名单ID */
    private Long blacklistId;

    /** 工号 */
    @Excel(name = "工号")
    private String employeeNo;

    /** 姓名（关联用户昵称，不落库） */
    @Excel(name = "姓名")
    private String nickName;

    /** 名单类型（1黑名单 2白名单） */
    @Excel(name = "名单类型", readConverterExp = "1=黑名单,2=白名单")
    private String listType;

    public Long getBlacklistId()
    {
        return blacklistId;
    }

    public void setBlacklistId(Long blacklistId)
    {
        this.blacklistId = blacklistId;
    }

    @NotBlank(message = "工号不能为空")
    @Size(min = 0, max = 30, message = "工号长度不能超过30个字符")
    public String getEmployeeNo()
    {
        return employeeNo;
    }

    public void setEmployeeNo(String employeeNo)
    {
        this.employeeNo = employeeNo;
    }

    public String getNickName()
    {
        return nickName;
    }

    public void setNickName(String nickName)
    {
        this.nickName = nickName;
    }

    public String getListType()
    {
        return listType;
    }

    public void setListType(String listType)
    {
        this.listType = listType;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("blacklistId", getBlacklistId())
            .append("employeeNo", getEmployeeNo())
            .append("nickName", getNickName())
            .append("listType", getListType())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}

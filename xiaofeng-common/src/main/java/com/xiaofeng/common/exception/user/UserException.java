package com.xiaofeng.common.exception.user;

import com.xiaofeng.common.exception.base.BaseException;

/**
 * 用户信息异常类
 * 
 * @author xiaofeng
 */
public class UserException extends BaseException
{
    private static final long serialVersionUID = 1L;

    public UserException(String code, Object[] args)
    {
        super("user", code, args, null);
    }
}

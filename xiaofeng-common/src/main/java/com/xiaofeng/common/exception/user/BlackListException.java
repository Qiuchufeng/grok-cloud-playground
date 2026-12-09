package com.xiaofeng.common.exception.user;

/**
 * 黑名单IP异常类
 * 
 * @author xiaofeng
 */
public class BlackListException extends UserException
{
    private static final long serialVersionUID = 1L;

    public BlackListException()
    {
        super("login.blocked", null);
    }
}

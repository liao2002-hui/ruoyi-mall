/**
 * 文件名称: MobileSecurityUtils.java
 * 作者: Codex
 * 创建日期: 2026-04-09
 * 文件描述: 会员端安全上下文读取工具。
 */
package com.ruoyi.user.util;

import com.ruoyi.common.core.constant.SecurityConstants;
import com.ruoyi.common.core.context.SecurityContextHolder;
import com.ruoyi.common.core.exception.ServiceException;
import com.ruoyi.common.core.utils.StringUtils;

/**
 * 会员端当前用户上下文工具。
 *
 * 核心功能:
 * 1. 读取网关透传到线程上下文中的会员 ID。
 * 2. 统一会员端接口在服务侧的当前用户获取方式。
 */
public final class MobileSecurityUtils
{
    private MobileSecurityUtils()
    {
    }

    /**
     * 获取当前登录会员 ID。
     *
     * @return 当前会员 ID
     */
    public static String getUserId()
    {
        String userId = SecurityContextHolder.get(SecurityConstants.DETAILS_USER_ID);
        if (StringUtils.isEmpty(userId))
        {
            throw new ServiceException("未获取到当前登录用户");
        }
        return userId;
    }
}

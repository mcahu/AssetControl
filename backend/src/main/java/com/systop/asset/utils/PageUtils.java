package com.systop.asset.utils;

import com.github.pagehelper.PageHelper;


/**
 * 分页工具类
 * 
 * @author mc
 */
public class PageUtils extends PageHelper
{
    /**
     * 设置请求分页数据
     */
    public static void startPage()
    {
        if(ServletUtils.getParameter("pageNum") == null || ServletUtils.getParameter("pageSize") == null){
            return;
        }
        Integer pageNum =Integer.valueOf(ServletUtils.getParameter("pageNum"));
        Integer pageSize =Integer.valueOf( ServletUtils.getParameter("pageSize"));
        PageHelper.startPage(pageNum, pageSize);
    }

    /**
     * 清理分页的线程变量
     */
    public static void clearPage()
    {
        PageHelper.clearPage();
    }
}

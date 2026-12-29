package com.ychs.web.sys_role_menu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ychs.web.sys_role_menu.entity.RoleMenu;
import com.ychs.web.sys_role_menu.entity.SaveMenuParm;

public interface RoleMenuService extends IService<RoleMenu> {
    /**
     * 保存分配的菜单
     * @param parm
     */
    void saveRoleMenu(SaveMenuParm parm);
}
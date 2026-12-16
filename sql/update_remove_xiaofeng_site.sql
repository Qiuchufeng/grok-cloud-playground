-- 删除侧栏「小峰官网」菜单（已有库升级用）
delete from sys_role_menu where menu_id = 4;
delete from sys_menu where menu_id = 4 and menu_name = '小峰官网';

-- 已有库增量脚本：用户工号、黑名单、Master 菜单、名单类型字典
-- 对应初始化脚本 sql/xiaofeng_20261117.sql 中的同名变更

alter table sys_user add column employee_no varchar(30) default null comment '工号';
alter table sys_user add unique key uk_sys_user_employee_no (employee_no);

update sys_user set employee_no = 'E000012345' where user_id = 1 and (employee_no is null or employee_no = '');
update sys_user set employee_no = 'E000012346' where user_id = 2 and (employee_no is null or employee_no = '');

create table sys_blacklist (
  blacklist_id      bigint(20)      not null auto_increment    comment '黑名单ID',
  employee_no       varchar(30)     not null                   comment '工号',
  list_type         char(1)         not null default '1'       comment '名单类型（1黑名单 2白名单）',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time       datetime                                   comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime                                   comment '更新时间',
  remark            varchar(500)    default null               comment '备注',
  primary key (blacklist_id),
  unique key uk_sys_blacklist_employee_no (employee_no)
) engine=innodb auto_increment=100 comment = '黑名单表';

insert into sys_blacklist values(1, 'E000012345', '1', 'admin', sysdate(), '', null, '初始化');
insert into sys_blacklist values(2, 'E000012346', '1', 'admin', sysdate(), '', null, '初始化');

insert into sys_menu values('5', 'Master', '0', '5', 'master',             null, '', '', 1, 0, 'M', '0', '0', '', 'peoples',  'admin', sysdate(), '', null, 'Master目录');
insert into sys_menu values('118',  '黑名单管理', '5', '1', 'blacklist',  'master/blacklist/index',   '', '', 1, 0, 'C', '0', '0', 'master:blacklist:list',   'user',          'admin', sysdate(), '', null, '黑名单管理菜单');
insert into sys_menu values('1061', '黑名单查询', '118', '1', '', '', '', '', 1, 0, 'F', '0', '0', 'master:blacklist:query',    '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('1062', '黑名单新增', '118', '2', '', '', '', '', 1, 0, 'F', '0', '0', 'master:blacklist:add',      '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('1063', '黑名单删除', '118', '3', '', '', '', '', 1, 0, 'F', '0', '0', 'master:blacklist:remove',   '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('1064', '黑名单导出', '118', '4', '', '', '', '', 1, 0, 'F', '0', '0', 'master:blacklist:export',   '#', 'admin', sysdate(), '', null, '');

insert into sys_role_menu values ('2', '5');
insert into sys_role_menu values ('2', '118');
insert into sys_role_menu values ('2', '1061');
insert into sys_role_menu values ('2', '1062');
insert into sys_role_menu values ('2', '1063');
insert into sys_role_menu values ('2', '1064');

insert into sys_dict_type values(11, '名单类型', 'master_list_type', '0', 'admin', sysdate(), '', null, '黑白名单类型');
insert into sys_dict_data values(30, 1, '黑名单', '1', 'master_list_type', '', 'danger',  'Y', '0', 'admin', sysdate(), '', null, '黑名单');
insert into sys_dict_data values(31, 2, '白名单', '2', 'master_list_type', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '白名单');

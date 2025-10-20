
create table sys_menu
(
    id          int auto_increment comment 'id'
        primary key,
    name        varchar(255) null comment '名称',
    path        varchar(255) null comment '路径',
    icon        varchar(255) null comment '图标',
    description varchar(255) null comment '描述',
    pid         int          null comment '父级id',
    page_path   varchar(255) null comment '页面路径',
    sort_num    int          null comment '排序'
)
    collate = utf8mb4_unicode_ci;

INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (1, '主页', '/home', 'el-icon-house', '主页', null, 'Home', 1);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (2, '系统管理', '', 'el-icon-menu', '系统管理', null, '', 2);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (3, '角色管理', '/role', '', '角色管理', 2, 'Role', 1);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (4, '菜单管理', '/menu', '', '菜单管理', 2, 'Menu', 2);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (5, '用户详情', '/user', '', '用户管理', 2, 'User', 3);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (52, '文件管理', '/file', '', '文件管理', 2, 'File', 4);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (73, '登陆管理', null, 'el-icon-coffee
', '登陆管理', null, null, 3);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (74, '登陆日志', '/log', null, '登陆日志', 73, 'Log', 1);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (75, '登陆记录', '/sign', null, '登陆记录', 73, 'Sign', 2);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (76, '公告管理', null, 'el-icon-s-grid', '公告管理', null, null, 4);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (77, '公告记录', '/notice', null, '公告记录', 76, 'Notice', 2);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (78, '公告中心', '/noticeCenter', null, '公告中心', 76, 'NoticeCenter', 1);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (79, '订单管理', null, 'el-icon-document', '订单管理', null, null, 5);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (80, '订单记录', '/orders', null, '订单记录', 79, 'Orders', 2);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (81, '订单中心', '/ordersCenter', null, '订单中心', 79, 'OrdersCenter', 1);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (82, '数据统计', null, 'el-icon-house', '数据统计', null, null, 6);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (84, '订单统计', '/statistics', null, '订单统计', 82, 'Statistics', 1);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (85, '人数统计', '/number', null, '人数统计', 82, 'Number', 2);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (86, '用户管理', null, 'el-icon-user', '用户管理', null, null, 7);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (87, '收货人', '/receive', null, '收货人', 86, 'Receive', 1);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (88, '送货人', '/publish', null, '送货人', 86, 'Publish', 2);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (89, '会员管理', '/member', null, '会员管理', 86, 'Member', 3);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (94, '评价管理', null, 'el-icon-coffee
', '评价管理', null, null, 9);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (95, '评论中心', '/comment', null, '评论中心', 94, 'Comment', 1);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (96, '评论记录', '/commentDetail', null, '评论记录', 94, 'CommentDetail', 2);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (97, '热门订单', '/ordersCollection', null, '热门订单', 79, 'OrdersCollection', 4);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (100, '系统介绍', '/introduceCenter', null, '系统介绍', 76, 'IntroduceCenter', 3);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (101, '主题管理', '/title', null, '主题管理', 2, 'Title', 5);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (102, '介绍记录', '/introduce', null, '介绍记录', 76, 'Introduce', 4);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (103, '热门评论', '/commentHot', null, '热门评论', 94, 'CommentHot', 3);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (106, '个人中心', null, 'el-icon-s-custom', '个人中心', null, null, 8);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (108, '个人订单', '/ordersUser', null, '个人订单', 106, 'OrdersUser', 2);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (109, '订单收藏', '/ordersCollectionUser', null, '订单收藏', 106, 'OrdersCollectionUser', 3);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (110, '个人登陆', '/signUser', null, '个人登陆', 106, 'SignUser', 6);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (111, '个人评论', '/commentUser', null, '个人评论', 106, 'CommentUser', 4);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (112, '问题统计', '/problemNum', null, '问题统计', 82, 'ProblemNum', 3);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (114, '问题管理', null, 'el-icon-document', '问题管理', null, null, 10);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (115, '问题记录', '/problem', null, '问题记录', 114, 'Problem', 2);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (116, '问题中心', '/problemDetail', null, '问题中心', 114, 'ProblemDetail', 1);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (117, '问题反馈', '/problemFeedback', null, '问题反馈', 114, 'ProblemFeedback', 3);
INSERT INTO sys_menu (id, name, path, icon, description, pid, page_path, sort_num) VALUES (118, '点赞评论', '/commentYeah', null, '点赞评论', 106, 'CommentYeah', 4);
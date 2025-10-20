
create table sys_dict
(
    name  varchar(255) null comment '名称',
    value varchar(255) null comment '内容',
    type  varchar(255) null comment '类型'
)
    collate = utf8mb4_unicode_ci;


INSERT INTO sys_dict (name, value, type) VALUES ('user', 'el-icon-user', 'icon');
INSERT INTO sys_dict (name, value, type) VALUES ('house', 'el-icon-house', 'icon');
INSERT INTO sys_dict (name, value, type) VALUES ('menu', 'el-icon-menu', 'icon');
INSERT INTO sys_dict (name, value, type) VALUES ('s-custom', 'el-icon-s-custom', 'icon');
INSERT INTO sys_dict (name, value, type) VALUES ('s-grid', 'el-icon-s-grid', 'icon');
INSERT INTO sys_dict (name, value, type) VALUES ('document', 'el-icon-document', 'icon');
INSERT INTO sys_dict (name, value, type) VALUES ('coffee', 'el-icon-coffee
', 'icon');
INSERT INTO sys_dict (name, value, type) VALUES ('s-marketing', 'el-icon-s-marketing', 'icon');
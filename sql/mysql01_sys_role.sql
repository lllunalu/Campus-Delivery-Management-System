
-- auto-generated definition
create table sys_role
(
    id          int auto_increment comment 'id'
        primary key,
    name        varchar(50)  null comment '名称',
    description varchar(255) null comment '描述',
    sign        varchar(50)  null comment '唯一标识'
)
    collate = utf8mb4_unicode_ci;


INSERT INTO sys_role (id, name, description, sign) VALUES (1, '管理员', '管理员', 'ROLE_ADMIN');
INSERT INTO sys_role (id, name, description, sign) VALUES (5, '收货人', '收货人', 'ROLE_RECEIVER');
INSERT INTO sys_role (id, name, description, sign) VALUES (6, '送货人', '送货人', 'ROLE_DELIVERER');
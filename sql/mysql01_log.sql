


-- auto-generated definition
create table log
(
    id       int auto_increment comment 'id'
        primary key,
    user     varchar(255) null comment '用户名称',
    location varchar(255) null comment '登录位置',
    time     varchar(255) null comment '登录时间',
    comment  varchar(255) null comment '备注'
)
    collate = utf8mb4_unicode_ci;



INSERT INTO log (id, user, location, time, comment) VALUES (117, '111', '陕西省西安市', '2022-12-18 00:56:01', null);

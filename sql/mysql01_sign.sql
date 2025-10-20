

create table sign
(
    id       int auto_increment comment 'id'
        primary key,
    user     varchar(255) null comment '用户名称',
    location varchar(255) null comment '打卡位置',
    time     varchar(255) null comment '打卡时间',
    comment  varchar(255) null comment '备注'
)
    collate = utf8mb4_unicode_ci;






INSERT INTO sign (id, user, location, time, comment) VALUES (17, '李美丽', '陕西省西安市', '2022-12-18', null);
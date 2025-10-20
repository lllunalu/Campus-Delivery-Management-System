
create table introduce
(
    id             int auto_increment
        primary key,
    name           varchar(255) null comment '标题',
    content        text         null comment '内容',
    time           varchar(255) null comment '时间',
    user_id        varchar(32)  null comment '发布人id',
    user_name      varchar(32)  null comment '发布人姓名',
    introduction   varchar(255) null comment '简介',
    target         varchar(255) null comment '目标',
    signify        varchar(255) null comment '使用说明',
    maintain_name  varchar(32)  null comment '维护人姓名',
    maintain_id    varchar(32)  null comment '维护人id',
    maintain_phone varchar(32)  null comment '维护人电话',
    shown          varchar(32)  null comment '是否显示'
)
    comment '系统介绍';


INSERT INTO introduce (id, name, content, time, user_id, user_name, introduction, target, signify, maintain_name, maintain_id, maintain_phone, shown) VALUES (1, 'tee1', '<p>tee1tee1tee1</p>', '2022-12-22 23:41:22', '16', '王兰花', 'tee1', 'tee1', 'tee1', 'tee1', null, 'tee1', '是');
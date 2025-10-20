
create table problem
(
    id             int auto_increment
        primary key,
    title          varchar(32)  null comment '问题标题',
    content        text         null comment '问题内容',
    img            varchar(255) null comment '图片',
    ask_people     varchar(32)  null comment '提问人',
    ask_id         varchar(32)  null comment '提问人id
',
    ask_time       varchar(255) null comment '提问时间',
    answer_content text         null comment '回复内容',
    answer_people  varchar(32)  null comment '回复人',
    answer_id      varchar(32)  null comment '回复人id',
    answer_time    varchar(255) null comment '回复时间',
    status         varchar(32)  null comment '状态'
);
create table problem
(
    id             int auto_increment
        primary key,
    title          varchar(32)  null comment '问题标题',
    content        text         null comment '问题内容',
    img            varchar(255) null comment '图片',
    ask_people     varchar(32)  null comment '提问人',
    ask_id         varchar(32)  null comment '提问人id
',
    ask_time       varchar(255) null comment '提问时间',
    answer_content text         null comment '回复内容',
    answer_people  varchar(32)  null comment '回复人',
    answer_id      varchar(32)  null comment '回复人id',
    answer_time    varchar(255) null comment '回复时间',
    status         varchar(32)  null comment '状态'
);


INSERT INTO problem (id, title, content, img, ask_people, ask_id, ask_time, answer_content, answer_people, answer_id, answer_time, status) VALUES (2, '问题1111', '<p>111</p>', 'http://localhost:8081/file/b16816578f454967993a10dbb37ae7cf.png', '王兰花', null, '2022-12-23 23:02:18', '<p>eeesss</p>', '王兰花', null, '2022-12-23 23:38:28', '已回答');
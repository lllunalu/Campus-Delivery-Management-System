
create table sys_user
(
    id               int auto_increment comment 'ID'
        primary key,
    username         varchar(50)                         null comment '用户名',
    password         varchar(50)                         null comment '密码',
    nickname         varchar(50)                         null comment '昵称',
    gender           varchar(2)                          null comment '性别',
    email            varchar(50)                         null comment '邮箱',
    que              varchar(50)                         null comment '密保问题',
    ans              varchar(50)                         null comment '密保答案',
    phone            varchar(50)                         null comment '电话',
    address          varchar(255)                        null comment '地址',
    version          int       default 1                 null comment '乐观锁',
    deleted          int       default 0                 null comment '逻辑删除',
    create_time      timestamp default CURRENT_TIMESTAMP null comment '创建时间',
    avatar_url       varchar(255)                        null comment '用户头像',
    role             varchar(50)                         null comment '角色',
    memb             varchar(10)                         null comment '是否会员',
    discount         varchar(10)                         null comment '会员优惠',
    red              varchar(10)                         null comment '会员红包',
    excellent        varchar(10)                         null comment '是否推荐',
    receive          int                                 null comment '接单次数',
    publish          int                                 null comment '下单次数',
    complaint        int                                 null comment '被投诉次数',
    yeah             int                                 null comment '被点赞次数',
    order_collection varchar(128)                        null comment '收藏订单',
    comment_yeah     varchar(128)                        null comment '点赞评论'
)
    comment '用户信息表' collate = utf8mb4_unicode_ci;



INSERT INTO sys_user (id, username, password, nickname, gender, email, que, ans, phone, address, version, deleted, create_time, avatar_url, role, memb, discount, red, excellent, receive, publish, complaint, yeah, order_collection, comment_yeah) VALUES (16, '111', '111', '王兰花', null, '875362272@qq.com', '111', '111', '111', '111', 39, 0, '2022-07-15 16:02:27', 'http://localhost:8081/file/39868120bd494be8ab2d772e43b26e8b.jpg', 'ROLE_ADMIN', null, null, null, null, 0, 0, 0, 0, '92491778', '17,25,25,25,25,25,27');
INSERT INTO sys_user (id, username, password, nickname, gender, email, que, ans, phone, address, version, deleted, create_time, avatar_url, role, memb, discount, red, excellent, receive, publish, complaint, yeah, order_collection, comment_yeah) VALUES (23, '222', '222', '张大壮', null, '875362272@qq.com', '222', '222', '222', '222', 17, 0, '2022-07-21 17:31:00', null, 'ROLE_RECEIVER', '是', '8折', '无', '是', null, null, null, 6, null, null);
INSERT INTO sys_user (id, username, password, nickname, gender, email, que, ans, phone, address, version, deleted, create_time, avatar_url, role, memb, discount, red, excellent, receive, publish, complaint, yeah, order_collection, comment_yeah) VALUES (24, '333', '333', '李美丽', null, '875362272@qq.com', '333', '333', '333', '333', 5, 0, '2022-12-03 18:35:12', null, 'ROLE_DELIVERER', '是', '9折', '1', '是', 1, 1, 1, 1, '92491778,-1829093374', null);
INSERT INTO sys_user (id, username, password, nickname, gender, email, que, ans, phone, address, version, deleted, create_time, avatar_url, role, memb, discount, red, excellent, receive, publish, complaint, yeah, order_collection, comment_yeah) VALUES (26, '123', '123', '123', '男', '123456.com', '111', '111', '12345612345', null, 2, 0, '2022-12-18 00:54:18', null, 'ROLE_RECEIVER', null, null, null, '是', null, null, null, 3, null, null);
INSERT INTO sys_user (id, username, password, nickname, gender, email, que, ans, phone, address, version, deleted, create_time, avatar_url, role, memb, discount, red, excellent, receive, publish, complaint, yeah, order_collection, comment_yeah) VALUES (27, '345', '345', '345', null, '345', null, null, '345', '345', 1, 0, '2022-12-20 23:12:48', null, 'ROLE_DELIVERER', null, null, null, '是', null, null, null, 2, null, null);
INSERT INTO sys_user (id, username, password, nickname, gender, email, que, ans, phone, address, version, deleted, create_time, avatar_url, role, memb, discount, red, excellent, receive, publish, complaint, yeah, order_collection, comment_yeah) VALUES (28, '223', '223', '张张张', '男', '123456.com', '111', '111', '12345612345', null, 2, 0, '2022-12-18 00:54:18', null, 'ROLE_RECEIVER', null, null, null, '否', null, null, null, 3, null, null);
INSERT INTO sys_user (id, username, password, nickname, gender, email, que, ans, phone, address, version, deleted, create_time, avatar_url, role, memb, discount, red, excellent, receive, publish, complaint, yeah, order_collection, comment_yeah) VALUES (29, '334', '334', '李李李', null, '345', null, null, '345', '345', 1, 0, '2022-12-20 23:12:48', null, 'ROLE_DELIVERER', null, null, null, '否', null, null, null, 2, null, null);
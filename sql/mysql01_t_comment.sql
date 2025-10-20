


-- auto-generated definition
create table t_comment
(
    id        int auto_increment
        primary key,
    user_id   int          null comment '评论人id',
    user_nick varchar(10)  null comment '评论人昵称',
    user_name varchar(10)  null comment '评论人学号',
    orders_id int          null comment '关联文章的id',
    origin_id int          null comment '最上级评论id',
    pid       int          null comment '父id',
    time      varchar(50)  null comment '评论时间',
    content   varchar(255) null comment '内容',
    yeah      int          null comment '点赞次数',
    yeah_user varchar(128) null comment '点赞人'
)
    collate = utf8mb4_unicode_ci;




INSERT INTO t_comment (id, user_id, user_nick, user_name, orders_id, origin_id, pid, time, content, yeah, yeah_user) VALUES (16, 16, null, null, 637714434, null, null, '2022-12-24 00:52:34', 'test11122', 0, null);
INSERT INTO t_comment (id, user_id, user_nick, user_name, orders_id, origin_id, pid, time, content, yeah, yeah_user) VALUES (17, 23, null, null, -1829093374, null, null, '2022-12-21 22:24:33', 'test222', 11, '24');
INSERT INTO t_comment (id, user_id, user_nick, user_name, orders_id, origin_id, pid, time, content, yeah, yeah_user) VALUES (25, 24, '李美丽', '333', -1829093374, null, null, '2022-12-21 23:01:30', '666', 7, '24,16,16,16');
INSERT INTO t_comment (id, user_id, user_nick, user_name, orders_id, origin_id, pid, time, content, yeah, yeah_user) VALUES (26, 24, '李美丽', '333', -1829093374, 17, 17, '2022-12-21 23:01:40', '777', 0, null);
INSERT INTO t_comment (id, user_id, user_nick, user_name, orders_id, origin_id, pid, time, content, yeah, yeah_user) VALUES (27, 16, '王兰花', '111', -1829093374, null, null, '2022-12-22 22:19:52', '333', 1, ',16');




create table notice
(
    id      int auto_increment
        primary key,
    name    varchar(255) null comment '标题',
    content text         null comment '内容',
    time    varchar(255) null comment '发布时间',
    user    varchar(255) null comment '发布人',
    img     varchar(255) null comment '封面',
    type    int          null comment '1-简单的公告，2富文本'
)
    collate = utf8mb4_unicode_ci;





INSERT INTO notice (id, name, content, time, user, img, type) VALUES (1, '周六周天校园代取系统不营业！', '<p>这周六周天因为举办校园歌手大赛，所以校园代取系统暂时不营业。周一恢复正常！</p>', '2022-12-12 22:11:33', '赵先生875', 'http://localhost:8081/file/ae0d1493eab3470b854daf170ccbc32e.png', 2);
INSERT INTO notice (id, name, content, time, user, img, type) VALUES (4, '测试公告', '<p>12313213213</p>', '2022-12-17 14:11:34', '王兰花', 'http://localhost:8081/file/39868120bd494be8ab2d772e43b26e8b.jpg', 2);
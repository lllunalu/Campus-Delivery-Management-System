
-- auto-generated definition
create table title
(
    id      int auto_increment
        primary key,
    content text        null comment '图片地址',
    usr     varchar(10) null comment '是否使用',
    nam     varchar(10) null comment '背景名称'
);



INSERT INTO title (id, content, usr, nam) VALUES (2, '![下载1.jpg](http://localhost:8081/file/b76e48fca1d443028dd0c2c023377ec3.jpg)', '否', 'nam2');
INSERT INTO title (id, content, usr, nam) VALUES (1960038401, '![下载2.jpeg](http://localhost:8081/file/8ead40a0bf2a49e9a3f8ad78f523b21f.jpeg)', '是', 'nam2');

create table sys_file
(
    id      int auto_increment comment '主键'
        primary key,
    name    varchar(255)         null comment '文件名称',
    type    varchar(255)         null comment '文件后缀',
    size    bigint               null comment '文件大小(kb)',
    url     varchar(255)         null comment '下载链接',
    md5     varchar(255)         null comment '文件md5',
    deleted tinyint(1) default 0 null comment '逻辑删除',
    enable  tinyint(1) default 1 null comment '是否禁用'
)
    collate = utf8mb4_unicode_ci;


INSERT INTO sys_file (id, name, type, size, url, md5, deleted, enable) VALUES (59, '目前只列出了知识点.docx', 'docx', 12, 'http://localhost:8081/file/bc2d6eb8b68249ef97b878ed2d126f69.docx', '1a717892e3fd906871da643da0b8a94e', 0, 1);
INSERT INTO sys_file (id, name, type, size, url, md5, deleted, enable) VALUES (60, '111.txt', 'txt', 0, 'http://localhost:8081/file/82defcacbc3e41379dc889653363d0c3.txt', '698d51a19d8a121ce581499d7b701668', 0, 1);
INSERT INTO sys_file (id, name, type, size, url, md5, deleted, enable) VALUES (61, '下载1.jpg', 'jpg', 44, 'http://localhost:8081/file/b76e48fca1d443028dd0c2c023377ec3.jpg', '2b14d885f9f1edb9c956880f8c652563', 0, 1);
INSERT INTO sys_file (id, name, type, size, url, md5, deleted, enable) VALUES (62, '下载2.jpeg', 'jpeg', 87, 'http://localhost:8081/file/8ead40a0bf2a49e9a3f8ad78f523b21f.jpeg', '198ff957759d8687ec0e4624a039c6d5', 0, 1);
INSERT INTO sys_file (id, name, type, size, url, md5, deleted, enable) VALUES (63, '下载1.jpg', 'jpg', 44, 'http://localhost:8081/file/b76e48fca1d443028dd0c2c023377ec3.jpg', '2b14d885f9f1edb9c956880f8c652563', 0, 1);
INSERT INTO sys_file (id, name, type, size, url, md5, deleted, enable) VALUES (64, '下载2.jpeg', 'jpeg', 87, 'http://localhost:8081/file/8ead40a0bf2a49e9a3f8ad78f523b21f.jpeg', '198ff957759d8687ec0e4624a039c6d5', 0, 1);
INSERT INTO sys_file (id, name, type, size, url, md5, deleted, enable) VALUES (65, '圣诞树.png', 'png', 82, 'http://localhost:8081/file/b16816578f454967993a10dbb37ae7cf.png', 'd0299e420c78ab9e557381473bdd6ca2', 0, 1);
INSERT INTO sys_file (id, name, type, size, url, md5, deleted, enable) VALUES (66, '圣诞树.png', 'png', 82, 'http://localhost:8081/file/b16816578f454967993a10dbb37ae7cf.png', 'd0299e420c78ab9e557381473bdd6ca2', 0, 1);
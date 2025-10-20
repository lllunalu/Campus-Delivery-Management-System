

create table orders
(
    id                int            not null comment 'id'
        primary key,
    no                varchar(50)    null comment '订单编号',
    name              varchar(100)   null comment '订单名称',
    price             decimal(10, 2) null comment '订单总价',
    content           text           null comment '订单内容（富文本）',
    time              varchar(50)    null comment '订单发布时间',
    state             varchar(10)    null comment '订单状态 待接单->配送中->待支付->已完成',
    publish_user_id   int            null comment '发布订单人ID',
    publish_user_name varchar(50)    null comment '发布订单人昵称',
    receive_user_id   int            null comment '接受订单人ID',
    receive_user_name varchar(50)    null comment '接受订单人昵称',
    payment_time      varchar(50)    null comment '支付时间（支付宝提供）',
    alipay_no         varchar(50)    null comment '支付宝交易号（支付宝提供）',
    return_time       varchar(50)    null comment '退款时间（支付宝提供）',
    collect_num       int            null comment '被收藏数量',
    collect_user      varchar(128)   null comment '被收藏人'
)
    collate = utf8mb4_unicode_ci;







INSERT INTO orders (id, no, name, price, content, time, state, publish_user_id, publish_user_name, receive_user_id, receive_user_name, payment_time, alipay_no, return_time, collect_num, collect_user) VALUES (-1829093374, '202212191671465157081', 'test01', 1.00, 'test01test01test01', '2022-12-19 23:52:37', '待支付', 23, '张大壮', 24, '李美丽', null, null, null, 1, '24');
INSERT INTO orders (id, no, name, price, content, time, state, publish_user_id, publish_user_name, receive_user_id, receive_user_name, payment_time, alipay_no, return_time, collect_num, collect_user) VALUES (-281370623, '202212201671538633549', '11', 11.00, '![下载1.jpg](http://localhost:8081/file/b76e48fca1d443028dd0c2c023377ec3.jpg)', '2022-12-20 20:17:13', '待接单', 23, '张大壮', null, null, null, null, null, 0, null);
INSERT INTO orders (id, no, name, price, content, time, state, publish_user_id, publish_user_name, receive_user_id, receive_user_name, payment_time, alipay_no, return_time, collect_num, collect_user) VALUES (16, '202212241671813891347', null, null, 'test111222', '2022-12-24 00:44:51', '待接单', 16, null, null, null, null, null, null, 0, null);
INSERT INTO orders (id, no, name, price, content, time, state, publish_user_id, publish_user_name, receive_user_id, receive_user_name, payment_time, alipay_no, return_time, collect_num, collect_user) VALUES (92491778, '202212171671257104338', '帮忙拿一个快递', 3.00, '![1.jpg](http://localhost:8081/file/39868120bd494be8ab2d772e43b26e8b.jpg)

谢谢', '2022-12-17 14:05:04', '已退款', 23, '张大壮', 24, '李美丽', '2022-12-17 14:07:50', '2022121722001487150502718609', '2022-12-17 14:09:48', 2, '16,24');
INSERT INTO orders (id, no, name, price, content, time, state, publish_user_id, publish_user_name, receive_user_id, receive_user_name, payment_time, alipay_no, return_time, collect_num, collect_user) VALUES (637714434, '202212161671173508170', '订单一号', 3.00, '我是你哥哥

![2.jpg](http://localhost:8081/file/71ea718cbe964bfba1cd613c6a58bb4c.jpg)

```java
public void test()
{
System.out.println("Hello World!");
}
```
', '2022-11-16 14:51:48', '已退款', 23, '张大壮', 24, '李美丽', '2022-12-16 19:29:51', '2022121622001487150502717825', '2022-12-16 19:43:39', 0, null);
package com.express.springboot.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONObject;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelWriter;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.ServletOutputStream;
import java.math.BigDecimal;
import java.net.URLEncoder;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.express.springboot.entity.Comment;
import com.express.springboot.entity.Log;
import com.express.springboot.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.express.springboot.common.Result;
import org.springframework.web.multipart.MultipartFile;
import com.express.springboot.entity.User;
import com.express.springboot.utils.TokenUtils;

import com.express.springboot.service.IOrdersService;
import com.express.springboot.entity.Orders;

import org.springframework.web.bind.annotation.RestController;
import springfox.documentation.spring.web.json.Json;

/**
 * <p>
 *  前端控制器
 * </p>
 */
@RestController
@RequestMapping("/orders")
public class OrdersController {

    @Resource
    private IOrdersService ordersService;
    @Autowired
    private UserService userService;

    // 收藏
    @PostMapping("/collect")
    public Result collect(@RequestBody String id) {
        System.out.println("yeah-id:"+id);
        QueryWrapper<Orders> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("id",id);
        Orders orders = ordersService.getOne(queryWrapper);
        int num = orders.getCollectNum();
        num++;
        orders.setCollectNum(num);

        User user = getUser();
        System.out.println("yeah-user:"+user);

        if(orders.getCollectUser()==null  || "".equals(orders.getCollectUser())){
            orders.setCollectUser(getUser().getId().toString());
        }else {
            String yeah = orders.getCollectUser();
            orders.setCollectUser(yeah+","+getUser().getId().toString());
        }
        //System.out.println("yeah-comment:"+comment);
        ordersService.updateById(orders);

        if(user.getOrderCollection()==null || "".equals(user.getOrderCollection())){
            user.setOrderCollection(id);
        }else {
            String yeah = user.getOrderCollection();
            user.setOrderCollection(yeah+","+id);
        }
        userService.updateUser(user);
        return Result.success();
    }


    @GetMapping("/count")
    public Result findPage(){
        HashMap res = new HashMap();
        QueryWrapper<Orders> queryWrapper = new QueryWrapper<>();
        Long four = ordersService.count(queryWrapper);
        Calendar now = Calendar.getInstance();
        Calendar ago = Calendar.getInstance();

        ago.add(Calendar.MONTH, -1);
        //2022-01  2022年01月
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("YYYY-MM-dd HH:mm:ss");
        queryWrapper.ge("time",simpleDateFormat.format(ago.getTime()));
        queryWrapper.le("time",simpleDateFormat.format(now.getTime()));
        Long three = ordersService.count(queryWrapper);
        res.put("three",three);
        res.put("four",four);
        JSONObject jsonObject = new JSONObject();
        jsonObject.append("three",three);
        jsonObject.append("four",four);
        return Result.success(jsonObject.toString());
    }


    // 新增或者更新
    @PostMapping
    public Result save(@RequestBody Orders orders) {

        User currentUser = TokenUtils.getCurrentUser();
        Integer userId = currentUser.getId();

        orders.setPublishUserId(userId);

        orders.setNo(DateUtil.format(new Date(), "yyyyMMdd") + System.currentTimeMillis());
        orders.setTime(DateUtil.now());
        orders.setState("待接单");
        orders.setCollectNum(0);

        ordersService.saveOrUpdate(orders);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        ordersService.removeById(id);
        return Result.success();
    }

    @PostMapping("/del/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        ordersService.removeByIds(ids);
        return Result.success();
    }

    @GetMapping
    public Result findAll() {
        return Result.success(ordersService.list());
    }

    @GetMapping("/{id}")
    public Result findOne(@PathVariable Integer id) {
        System.out.println("id-id:"+id);
        return Result.success(ordersService.getById(id));
    }

    @GetMapping("/pageUser")
    public Result pageUser() {
        //System.out.println("pageReceive-id"+id);
        QueryWrapper<Orders> queryWrapper = new QueryWrapper<>();
        queryWrapper.and(wrapper -> wrapper.eq("publish_user_id", getUser().getId()).or().eq("receive_user_id", getUser().getId()));
        return Result.success(ordersService.page(new Page<>(1, 5), queryWrapper));
    }


    @GetMapping("/pageAll")
    public Result findPageAll(@RequestParam(defaultValue = "") String name,
                           @RequestParam Integer pageNum,
                           @RequestParam Integer pageSize) {
        QueryWrapper<Orders> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("id");
        if (!"".equals(name)) {
            queryWrapper.like("name", name);
        }
        return Result.success(ordersService.page(new Page<>(pageNum, pageSize), queryWrapper));
    }

    @GetMapping("/pagePublish")
    public Result findPagePublish(@RequestParam(defaultValue = "") String id) {
        //System.out.println("pageReceive-id"+id);
        QueryWrapper<Orders> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("publish_user_id",id);
        return Result.success(ordersService.page(new Page<>(1, 5), queryWrapper));
    }

    @GetMapping("/pageReceive")
    public Result findPageReceive(@RequestParam(defaultValue = "") String id) {
        //System.out.println("pageReceive-id"+id);
        QueryWrapper<Orders> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("receive_user_id",id);
        return Result.success(ordersService.page(new Page<>(1, 5), queryWrapper));
    }

    @GetMapping("/pageCollect")
    public Result pageCollect(@RequestParam(defaultValue = "") String id) {
        //System.out.println("pageReceive-id"+id);
        QueryWrapper<Orders> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("collect_num");
        queryWrapper.ge("collect_num",1);
        return Result.success(ordersService.page(new Page<>(1, 5), queryWrapper));
    }

    @GetMapping("/pageCollectUser")
    public Result pageCollectUser(@RequestParam(defaultValue = "") String id) {
        //System.out.println("pageReceive-id"+id);
        QueryWrapper<Orders> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("collect_user",TokenUtils.getCurrentUser().getId());
        return Result.success(ordersService.page(new Page<>(1, 5), queryWrapper));
    }

    @GetMapping("/page")
    public Result findPage(@RequestParam(defaultValue = "") String name,
                           @RequestParam Integer pageNum,
                           @RequestParam Integer pageSize) {
        QueryWrapper<Orders> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("id");
        if (!"".equals(name)) {
            queryWrapper.like("name", name);
        }
        //如果不是管理员的话，只查询出属于自己的订单
        if (!"ROLE_ADMIN".equals(getUser().getRole())){
            //如果是收货人，则通过发出订单ID查询
            if ("ROLE_RECEIVER".equals(getUser().getRole())){
                queryWrapper.eq("publish_user_id",getUser().getId());
            }
            if ("ROLE_DELIVERER".equals(getUser().getRole())){
                //否则通过，接受订单ID查询
                queryWrapper.eq("receive_user_id",getUser().getId());
            }
        }
        return Result.success(ordersService.page(new Page<>(pageNum, pageSize), queryWrapper));
    }

    /**
     *
     * 操作订单
     * */

    //订单状态:待接单->配送中->待支付->已完成
    //ROLE_ADMIN 管理员
    //ROLE_RECEIVER 收货人
    //ROLE_DELIVERER 送货人


    @GetMapping("/operate/{id}")
    public synchronized Result operateOrder(@PathVariable Integer id) {
            Orders order = ordersService.getById(id);
            //如果是配送状态下的话，需要检验订单是否为自己的，如果是自己的话，可以继续下一步
            if ("配送中".equals(order.getState())){
                if (order.getReceiveUserId()==getUser().getId()){
                    //表明订单是自己的，则可以继续设置订单状态
                    order.setState("待支付");
                }
            }
            //如果身份是送货人,需要处理 待接单 和 配送中 状态下的订单
            if ("ROLE_DELIVERER".equals(getUser().getRole())){
                //如果 待接单 状态下的订单，就把订单设置为 配送中，并设置配送人的信息
                if ("待接单".equals(order.getState())){
                    order.setState("配送中");
                    order.setReceiveUserId(getUser().getId());
                    order.setReceiveUserName(getUser().getNickname());
                }
            }
            if ("ROLE_ADMIN".equals(getUser().getRole())){
                return Result.error("601","管理员不能操作订单流程");
            }
            ordersService.updateById(order);
        return Result.success();
    }


    private User getUser() {
        return TokenUtils.getCurrentUser();
    }

}


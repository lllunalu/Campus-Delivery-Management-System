package com.express.springboot.controller;


import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.express.springboot.common.Result;
import com.express.springboot.entity.Log;
import com.express.springboot.entity.Sign;
import com.express.springboot.entity.User;
import com.express.springboot.service.LogService;
import com.express.springboot.service.SignService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 */
@RestController
@RequestMapping("/log")
public class LogController {

    @Resource
    LogService logService;

    @GetMapping("/count")
    public Result findPage(){
        QueryWrapper<Log> queryWrapper = new QueryWrapper<>();
        Calendar now = Calendar.getInstance();
        Calendar ago = Calendar.getInstance();
        ago.add(Calendar.MONTH, -1);

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("YYYY-MM-dd HH:mm:ss");
        //System.out.println("now:"+simpleDateFormat.format(now.getTime()));
        //System.out.println("ago:"+simpleDateFormat.format(ago.getTime()));

        queryWrapper.ge("time",simpleDateFormat.format(ago.getTime()));
        queryWrapper.le("time",simpleDateFormat.format(now.getTime()));
        Long two = logService.count(queryWrapper);
        //System.out.println("two:"+two);
        return Result.success(two);
    }

    // 新增或者更新
    @PostMapping
    public Result save(@RequestBody Log log) {
        if (log.getId() == null){
            log.setTime(DateUtil.now());
        }
        logService.saveOrUpdate(log);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        logService.removeById(id);
        return Result.success();
    }

    @PostMapping("/del/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        logService.removeByIds(ids);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result findOne(@PathVariable Integer id) {
        return Result.success(logService.getById(id));
    }

    @GetMapping("/page")
    public Result findPage(@RequestParam String name,
                           @RequestParam Integer pageNum,
                           @RequestParam Integer pageSize) {
        QueryWrapper<Log> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("user", name);
        queryWrapper.orderByDesc("time");
        return Result.success(logService.page(new Page<>(pageNum, pageSize),queryWrapper ));
    }

}


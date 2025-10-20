package com.express.springboot.controller;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.express.springboot.common.Result;
import com.express.springboot.entity.Orders;
import com.express.springboot.entity.Title;
import com.express.springboot.entity.User;
import com.express.springboot.service.IOrdersService;
import com.express.springboot.service.TitleService;
import com.express.springboot.utils.TokenUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 */
@RestController
@RequestMapping("/title")
public class TitleController {

    @Resource
    private TitleService titleService;


    // 新增或者更新
    @PostMapping
    public Result save(@RequestBody Title title) {
        titleService.saveOrUpdate(title);
        return Result.success();
    }

    @GetMapping("/one")
    public Result findPageAll() {
        QueryWrapper<Title> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("usr","是");
        String content = titleService.getOne(queryWrapper).getContent();
        String substring = content.substring(content.indexOf("(")+1, content.indexOf(")"));
        return Result.success(substring);

    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        System.out.println("id:"+id);
        titleService.removeById(id);
        return Result.success();
    }

    @PostMapping("/del/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        titleService.removeByIds(ids);
        return Result.success();
    }

    @GetMapping
    public Result findAll() {
        return Result.success(titleService.list());
    }

    @GetMapping("/{id}")
    public Result findOne(@PathVariable Integer id) {
        return Result.success(titleService.getById(id));
    }


    @GetMapping("/pageAll")
    public Result findPageAll(@RequestParam(defaultValue = "") String name,
                           @RequestParam Integer pageNum,
                           @RequestParam Integer pageSize) {
        System.out.println("name:"+name);
        QueryWrapper<Title> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("id");
        titleService.page(new Page<>(pageNum, pageSize), queryWrapper);
        System.out.println("end");
        return Result.success(titleService.page(new Page<>(pageNum, pageSize), queryWrapper));

    }


    @GetMapping("/page")
    public Result findPage(@RequestParam(defaultValue = "") String name,
                           @RequestParam Integer pageNum,
                           @RequestParam Integer pageSize) {
        QueryWrapper<Title> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("id");
        return Result.success(titleService.page(new Page<>(pageNum, pageSize), queryWrapper));
    }


    private User getUser() {
        return TokenUtils.getCurrentUser();
    }

}


package com.express.springboot.controller;


import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.express.springboot.common.Result;
import com.express.springboot.entity.Sign;
import com.express.springboot.entity.User;
import com.express.springboot.service.SignService;
import com.express.springboot.utils.TokenUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 */
@RestController
@RequestMapping("/sign")
public class SignController {

    @Resource
    SignService signService;

    // 新增或者更新
    @PostMapping
    public Result save(@RequestBody Sign sign) {
        String today = DateUtil.today();
        QueryWrapper<Sign> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user",sign.getUser());
        queryWrapper.eq("time",today);
        Sign one = signService.getOne(queryWrapper);
        if (one!= null){
            return Result.error("-1","您今天已经打过卡了");
        }
        if (sign.getId() == null){
            sign.setTime(DateUtil.today());
        }
        signService.saveOrUpdate(sign);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        signService.removeById(id);
        return Result.success();
    }

    @PostMapping("/del/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        signService.removeByIds(ids);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result findOne(@PathVariable Integer id) {
        return Result.success(signService.getById(id));
    }

    @GetMapping("/pageUser")
    public Result pageUser(@RequestParam String name,
                           @RequestParam Integer pageNum,
                           @RequestParam Integer pageSize) {
        QueryWrapper<Sign> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("user", TokenUtils.getCurrentUser().getNickname());
        return Result.success(signService.page(new Page<>(pageNum, pageSize),queryWrapper ));
    }

    @GetMapping("/page")
    public Result findPage(@RequestParam String name,
                           @RequestParam Integer pageNum,
                           @RequestParam Integer pageSize) {
        QueryWrapper<Sign> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("user", name);
        return Result.success(signService.page(new Page<>(pageNum, pageSize),queryWrapper ));
    }

    private User getUser() {
        return TokenUtils.getCurrentUser();
    }

}


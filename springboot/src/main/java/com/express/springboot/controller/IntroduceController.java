package com.express.springboot.controller;


import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.express.springboot.common.Result;
import com.express.springboot.entity.Introduce;
import com.express.springboot.entity.Notice;
import com.express.springboot.service.IntroduceService;
import com.express.springboot.service.NoticeService;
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
@RequestMapping("/introduce")
public class IntroduceController {
    @Resource
    private IntroduceService introduceService;

    private final String now = DateUtil.now();

    // 新增或者更新
    @PostMapping
    public Result save(@RequestBody Introduce introduce) {
        if (introduce.getId() == null) {
            introduce.setTime(DateUtil.now());
            introduce.setUserId(TokenUtils.getCurrentUser().getId().toString());
            introduce.setUserName(TokenUtils.getCurrentUser().getNickname());
        }
        introduceService.saveOrUpdate(introduce);
        return Result.success();
    }

    @GetMapping("/show")
    public Result findByType() {
        QueryWrapper<Introduce> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("shown", "是");
        Introduce introduce = introduceService.getOne(queryWrapper);
        System.out.println("introduce:"+introduce);
        return Result.success(introduce);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        introduceService.removeById(id);
        return Result.success();
    }

    @PostMapping("/del/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        introduceService.removeByIds(ids);
        return Result.success();
    }

    @GetMapping
    public Result findAll() {
        return Result.success(introduceService.list());
    }


    @GetMapping("/{id}")
    public Result findOne(@PathVariable Integer id) {
        return Result.success(introduceService.getById(id));
    }

    @GetMapping("/page")
    public Result findPage(
                           @RequestParam Integer pageNum,
                           @RequestParam Integer pageSize) {
        QueryWrapper<Introduce> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("id");
        return Result.success(introduceService.page(new Page<>(pageNum, pageSize), queryWrapper));
    }

}


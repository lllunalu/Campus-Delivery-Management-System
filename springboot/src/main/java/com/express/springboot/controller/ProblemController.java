package com.express.springboot.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.express.springboot.common.Result;
import com.express.springboot.entity.Notice;
import com.express.springboot.entity.Orders;
import com.express.springboot.entity.Problem;
import com.express.springboot.service.NoticeService;
import com.express.springboot.service.ProblemService;
import com.express.springboot.utils.TokenUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 */
@RestController
@RequestMapping("/problem")
public class ProblemController {
    @Resource
    private ProblemService problemService;

    private final String now = DateUtil.now();

    @GetMapping("/count")
    public Result findPage(){
        HashMap res = new HashMap();
        QueryWrapper<Problem> queryWrapper = new QueryWrapper<>();
        Long one = problemService.count(queryWrapper);
        Calendar now = Calendar.getInstance();
        Calendar ago = Calendar.getInstance();
        ago.add(Calendar.MONTH, -1);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("YYYY-MM-dd HH:mm:ss");
        queryWrapper.ge("ask_time",simpleDateFormat.format(ago.getTime()));
        queryWrapper.le("ask_time",simpleDateFormat.format(now.getTime()));
        Long three = problemService.count(queryWrapper);

        QueryWrapper<Problem> queryWrapper1 = new QueryWrapper<>();
        queryWrapper1.eq("status","已回答");
        Long two = problemService.count(queryWrapper1);
        res.put("three",three);
        res.put("two",two);
        res.put("one",one);
        JSONObject jsonObject = new JSONObject();
        jsonObject.append("three",three);
        jsonObject.append("two",two);
        jsonObject.append("one",one);
        return Result.success(jsonObject.toString());
    }

    // 新增或者更新
    @PostMapping
    public Result save(@RequestBody Problem problem) {
        if (problem.getId() == null) {
            problem.setAskTime(DateUtil.now());
            problem.setAskPeople(TokenUtils.getCurrentUser().getNickname());
            problem.setStatus("已提问");
        }else {
            problem.setAnswerTime(DateUtil.now());
            problem.setAnswerPeople(TokenUtils.getCurrentUser().getNickname());
            problem.setStatus("已回答");
        }

        problemService.saveOrUpdate(problem);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        problemService.removeById(id);
        return Result.success();
    }

    @PostMapping("/del/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        problemService.removeByIds(ids);
        return Result.success();
    }

    @GetMapping
    public Result findAll() {
        return Result.success(problemService.list());
    }

    /**
     * 根据类型查询公告
     * @param
     * @return
     */
    @GetMapping("/type")
    public Result findByType() {
        QueryWrapper<Problem> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", "已回答");
        return Result.success(problemService.list(queryWrapper));
    }

    @GetMapping("/{id}")
    public Result findOne(@PathVariable Integer id) {
        return Result.success(problemService.getById(id));
    }

    @GetMapping("/page")
    public Result findPage(@RequestParam(defaultValue = "") String name,
                           @RequestParam(required = false) Integer type,
                           @RequestParam Integer pageNum,
                           @RequestParam Integer pageSize) {
        QueryWrapper<Problem> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("id");
        return Result.success(problemService.page(new Page<>(pageNum, pageSize), queryWrapper));
    }

}


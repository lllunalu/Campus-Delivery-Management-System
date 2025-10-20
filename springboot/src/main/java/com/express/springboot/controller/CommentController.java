package com.express.springboot.controller;


import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.express.springboot.common.Result;
import com.express.springboot.entity.Comment;
import com.express.springboot.entity.User;
import com.express.springboot.mapper.CommentMapper;
import com.express.springboot.mapper.UserMapper;
import com.express.springboot.service.CommentService;
import com.express.springboot.service.UserService;
import com.express.springboot.utils.TokenUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * <p>
 *  前端控制器
 * </p>
 */
@RestController
@RequestMapping("/comment")
public class CommentController {

    @Resource
    private CommentService commentService;
    // Spring帮你接管这个类，并保证全局唯一一个，不多占内存 IOC
    //唯一的一个，

    @Autowired//Spring提供的自动注入
    private UserService userService;

    @PostMapping("/update")
    public Result update(@RequestBody Comment comment) {
        System.out.println("comment:"+comment);
        comment.setTime(DateUtil.now());
        commentService.updateById(comment);
        return Result.success();
    }

    // 新增或者更新
    @PostMapping
    public Result save(@RequestBody Comment comment) {
        comment.setTime(DateUtil.now());
        if (comment.getPid() != null) {  // 判断如果是回复，进行处理
                Integer pid = comment.getPid();
                Comment pComment = commentService.getById(pid);
                if (pComment.getOriginId() != null) {  // 如果当前回复的父级有祖宗，那么就设置相同的祖宗
                    comment.setOriginId(pComment.getOriginId());
                } else {  // 否则就设置父级为当前回复的祖宗
                    comment.setOriginId(comment.getPid());
                }

        }
        comment.setYeahUser("");
        comment.setYeah(0);
        //mybatis plus
        //存储逻辑
        commentService.save(comment);
        return Result.success();
    }

    // 点赞
    @PostMapping("/yeah")
    public Result yeah(@RequestBody String id) {
        //System.out.println("yeah-id:"+id);
        QueryWrapper<Comment> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("id",id);
        Comment comment = commentService.getOne(queryWrapper);
        int num = comment.getYeah();
        num++;
        comment.setYeah(num);

        User user = getUser();
        System.out.println("yeah-user:"+user);

        if(comment.getYeahUser()==null || "".equals(comment.getYeahUser())){
            comment.setYeahUser(getUser().getId().toString());
        }else {
            String yeah = comment.getYeahUser();
            comment.setYeahUser(yeah+","+getUser().getId().toString());
        }
        //System.out.println("yeah-comment:"+comment);
        commentService.updateById(comment);

        if(user.getCommentYeah()==null || "".equals(user.getCommentYeah())){
            user.setCommentYeah(id);
        }else {
            String yeah = user.getCommentYeah();
            user.setCommentYeah(yeah+","+id);
        }
        userService.updateUser(user);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        commentService.removeById(id);
        return Result.success();
    }

    @PostMapping("/del/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        commentService.removeByIds(ids);
        return Result.success();
    }

    @GetMapping
    public Result findAll() {
        return Result.success(commentService.list());
    }

    @GetMapping("/tree/{ordersId}")
    //评论功能思路
    //1.首先查出该文章下面的所有评论通过左联查询id
    //2.找到所有originID为null的，这样就表示，他已经是最外层的评论了
    //3.现在对每一个最外层评论进行判断处理
    //4.把这条子评论设置为最外层评论的子评论
    //5.对每一个子评论进行判断
    //6.找到当前子评论的父级
    //7.找父级评论的用户id和用户昵称，如果存在就设置给当前的回复对象
    public Result findTree(@PathVariable Integer ordersId) {
        //1.首先查出该文章下面的所有评论通过左联查询id
        List<Comment> ordersComments = commentService.findCommentDetail(ordersId);
        //2.找到所有originID为null的，这个集合里面都是最外层评论
        List<Comment> originList = ordersComments.stream().filter(comment -> comment.getOriginId() == null).collect(Collectors.toList());
        //3.现在对每一个最外层评论进行判断处理
        for (Comment origin : originList) {
        //4.找出每一个外层评论和子评论ID所对应的子评论
            List<Comment> comments = ordersComments.stream().filter(comment -> origin.getId().equals(comment.getOriginId())).collect(Collectors.toList());  // 表示回复对象集合
        //5.对每一个子评论进行判断
            comments.forEach(comment -> {
        //6.找到当前评论的父级
                Optional<Comment> pComment = ordersComments.stream().filter(c1 -> c1.getId().equals(comment.getPid())).findFirst();
        //7.找到父级评论的用户id和用户昵称，如果存在就设置给当前的回复对象
                pComment.ifPresent((v -> {
                    comment.setPUserId(v.getUserId());
                    comment.setPNickname(v.getNickname());
                }));
            });
        //4.5把这条子评论设置为最外层评论的子评论
            origin.setChildren(comments);
        }
        return Result.success(originList);
    }

    @GetMapping("/{id}")
    public Result findOne(@PathVariable Integer id) {
        return Result.success(commentService.getById(id));
    }

    @GetMapping("/page")
    public Result findPage(@RequestParam(defaultValue = "") String name,
            @RequestParam Integer pageNum,
                           @RequestParam Integer pageSize) {
        QueryWrapper<Comment> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("id");
        if (!"".equals(name)) {
            queryWrapper.like("name", name);
        }
        //如果不是管理员的话，只查询出属于自己的订单
        if (!"ROLE_ADMIN".equals(getUser().getRole())){
            queryWrapper.eq("user_id",getUser().getId());
        }
        return Result.success(commentService.page(new Page<>(pageNum, pageSize), queryWrapper));
    }

    @GetMapping("/pageUser")
    public Result pageUser(
            @RequestParam Integer pageNum,
            @RequestParam Integer pageSize) {
        QueryWrapper<Comment> queryWrapper = new QueryWrapper<>();

        queryWrapper.ge("user_id",getUser().getId());
        return Result.success(commentService.page(new Page<>(pageNum, pageSize), queryWrapper));
    }

    @GetMapping("/pageHot")
    public Result findPageHot(
                           @RequestParam Integer pageNum,
                           @RequestParam Integer pageSize) {
        QueryWrapper<Comment> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("yeah");
        queryWrapper.ge("yeah",1);
        return Result.success(commentService.page(new Page<>(pageNum, pageSize), queryWrapper));
    }

    @GetMapping("/pageYeah")
    public Result pageYeah(
            @RequestParam Integer pageNum,
            @RequestParam Integer pageSize) {
        QueryWrapper<Comment> queryWrapper = new QueryWrapper<>();
        queryWrapper.ge("yeah_user",getUser().getId());
        return Result.success(commentService.page(new Page<>(pageNum, pageSize), queryWrapper));
    }

    private User getUser() {
        return TokenUtils.getCurrentUser();
    }


}


package com.express.springboot.controller;


import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.express.springboot.common.Constants;
import com.express.springboot.common.Result;
import com.express.springboot.config.interceptor.AuthAccess;
import com.express.springboot.controller.dto.UserDTO;
import com.express.springboot.entity.Orders;
import com.express.springboot.entity.User;
import com.express.springboot.mapper.UserMapper;
import com.express.springboot.service.UserService;
import com.express.springboot.utils.RedisUtils;
import com.express.springboot.utils.TokenUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;


/**
 * <p>
 * 用户信息表 前端控制器
 * </p>
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;
    @Resource
    private UserMapper userMapper;
    @Autowired
    private RedisUtils redisUtils;
    @Resource
    private JavaMailSender mailSender;

    @GetMapping("/count")
    public Result findPage(){
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        Long one = userService.count(queryWrapper);
        //System.out.println("one:"+one);
        return Result.success(one);
    }

    @GetMapping("/pageMember")
    public Result pageMember(){
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("memb","是");
        return Result.success(userService.page(new Page<>(1, 5), queryWrapper));
    }

    @GetMapping("/pageExcellent")
    public Result findPageExcellent(@RequestParam String type){
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("role",type);
        queryWrapper.eq("excellent","是");
        queryWrapper.orderByDesc("yeah");
        return Result.success(userService.page(new Page<>(1, 5), queryWrapper));
    }

    @GetMapping("/pageUser")
    public Result findPageUser(@RequestParam Integer id){
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id",id);
        return Result.success(userService.page(new Page<>(1, 5), queryWrapper));
    }

    @GetMapping("/pageType")
    public Result findPageType(@RequestParam Integer pageNum,
                           @RequestParam Integer pageSize,
                           @RequestParam(defaultValue = "") String nickname,
                            @RequestParam(defaultValue = "") String type){
        IPage<User> page = new Page<User>(pageNum,pageSize);
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("nickname",nickname);
        queryWrapper.eq("role",type);
        return Result.success(userService.page(new Page<>(pageNum, pageSize),queryWrapper));
    }

    @GetMapping("/page")
    public Result findPage(@RequestParam    Integer pageNum,
                                @RequestParam Integer pageSize,
                                @RequestParam(defaultValue = "") String nickname){
        IPage<User> page = new Page<User>(pageNum,pageSize);
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        //如果不是管理员的话，只查询出属于自己的信息
        if (!"ROLE_ADMIN".equals(getUser().getRole())){
            queryWrapper.eq("id",getUser().getId());

        }
        return Result.success(userService.page(new Page<>(pageNum, pageSize),queryWrapper));
    }

    // 登陆
    @PostMapping("/login")
    public Result login(@RequestBody UserDTO userDTO){
        String username=userDTO.getUsername();
        String password=userDTO.getPassword();
        if (StrUtil.isBlank(username) || StrUtil.isBlank(password) ){
            return Result.error(Constants.CODE_400,"参数错误");
        }
        UserDTO dto = userService.login(userDTO);
        return Result.success(dto);
    }

    // 注册
    @PostMapping("/register")
    public Result register(@RequestBody UserDTO userDTO){
        String username=userDTO.getUsername();
        String password=userDTO.getPassword();
        userDTO.setRole("ROLE_RECEIVER");
        if (StrUtil.isBlank(username) || StrUtil.isBlank(password) ){
            return Result.error(Constants.CODE_400,"参数错误");
        }
        return Result.success(userService.register(userDTO));
    }

    @PostMapping("/addReceive")
    public Result addUserDeliverer(@RequestBody User user){
        user.setRole("ROLE_DELIVERER");
        return Result.success(userService.addUser(user));
    }
    @PostMapping("/updateReceive")
    public Result updateUserDeliverer(@RequestBody User user){
        user.setRole("ROLE_DELIVERER");
        return Result.success(userService.updateUser(user));
    }

    @PostMapping
    public Result addUser(@RequestBody User user){
        return Result.success(userService.addUser(user));
    }

    @PutMapping
    public Result updateUser(@RequestBody User user){
        return Result.success(userService.updateUser(user));
    }

    @DeleteMapping("/{id}")
    public Result deleteUser(@PathVariable Integer id){
        return Result.success(userMapper.deleteById(id)==1);
    }

    // 找回密码
    @GetMapping("/username/{username}")
    public Result selectUserByUsername(@PathVariable String username){
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username",username);
        User one = userService.getOne(queryWrapper);
        if (one!=null){
            return Result.success(userService.getOne(queryWrapper));
        }
        return Result.error();
    }

    @PostMapping("/del/batch")
    public Result deleteBatchUser(@RequestBody List<Integer> ids){
        return Result.success(userService.removeByIds(ids));
    }

    @GetMapping("/role/{role}")
    public Result findUsersByRole(@PathVariable String role) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("role", role);
        List<User> list = userService.list(queryWrapper);
        return Result.success(list);
    }

    @AuthAccess
    @GetMapping("/forget/question/{username}")
    public Result forgetQuestion(@PathVariable String username){

        //通过username查询这个人的所有信息
        LambdaQueryWrapper<User> lambdaQueryWrapper=new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(User::getUsername,username);
        User user = userMapper.selectOne(lambdaQueryWrapper);
        //讲这个人的信息返回
        return Result.success(user);
    }

    @AuthAccess
    @PostMapping("/forget/emailCheck")
    public Result questionCheck(@RequestBody User user){
        LambdaQueryWrapper<User> lambdaQueryWrapper=new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(User::getUsername,user.getUsername());
        User u = userMapper.selectOne(lambdaQueryWrapper);
        String codeKey=u.getUsername()+"_"+u.getEmail();
        if (redisUtils.get(codeKey).equals(user.getCode())){
            return Result.success();
        }
        return Result.error();
    }

    @AuthAccess
    @GetMapping("/forget/email/{username}")
    public Result forgetEmail(@PathVariable String username){
        //传入一个人的username，通过username查询邮箱和ID，生成一个值，把这个值放到redis中，并且向该用户发送邮件，
        UserDTO userDTO = userMapper.code(username);
        if (userDTO==null){
            return Result.error(Constants.CODE_402,"该账号不存在,请核验后再输入");
        }
        String email=userDTO.getEmail();
        String codeKey=username+"_"+email;
        if (redisUtils.hasKey(codeKey)){
            return Result.error(Constants.CODE_600,"验证码已经发送(5分钟刷新)，请注意查看邮箱信息");
        }
        String code = RandomUtil.randomNumbers(4);
        redisUtils.set(codeKey,code,60*5);
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("2835744581@qq.com");
        message.setTo(email);
        message.setSubject("【校园代收系统】修改密码邮箱验证");
        message.setText("您本次邮箱验证的密码是"+code+"，有效期5分钟 ，请妥善保管");
        mailSender.send(message);
        return Result.success("验证码发送成功，请前往自己的邮箱查看");
    }

    @AuthAccess
    @PostMapping("/forget/questionCheck")
    public Result EmailCheck(@RequestBody User user){
        LambdaQueryWrapper<User> lambdaQueryWrapper=new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(User::getUsername,user.getUsername());
        User u = userMapper.selectOne(lambdaQueryWrapper);
        if (user.getAns().equals(u.getAns())){
            return Result.success("验证成功");
        }
        return Result.error();
    }


    @AuthAccess
    @PostMapping("/forget/changePassword")
    public Result changePassword(@RequestBody User user){
        LambdaQueryWrapper<User> lambdaQueryWrapper=new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(User::getUsername,user.getUsername());
        User u = userMapper.selectOne(lambdaQueryWrapper);
        u.setPassword(user.getPassword());
        userMapper.updateById(u);
        return Result.success();
    }

    private User getUser() {
        return TokenUtils.getCurrentUser();
    }


}


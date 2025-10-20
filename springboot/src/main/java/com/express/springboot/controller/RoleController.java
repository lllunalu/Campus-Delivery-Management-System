package com.express.springboot.controller;


import com.express.springboot.config.interceptor.AuthAccess;
import com.express.springboot.entity.Role;
import com.express.springboot.entity.User;
import com.express.springboot.mapper.UserMapper;
import com.express.springboot.service.RoleService;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.express.springboot.common.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 */
@RestController
@RequestMapping("/role")
public class RoleController {
    @Resource
    private RoleService roleService;

    @Resource
    private UserMapper userMapper;

    // 新增或者更新
    @PostMapping
    public Result save(@RequestBody Role role) {
        roleService.saveOrUpdate(role);
        return Result.success();
    }

    @AuthAccess
    //转换角色身份
    @GetMapping("/change/{id}")
    public Result save(@PathVariable Integer id) {
        //通过传入的ID转换身份，如果是管理员的话就不转换
        User user = userMapper.selectById(id);
        //如果是管理员的话，直接返回是管理员，不能转换
        if ("ROLE_ADMIN".equals(user.getRole())){
            return Result.error("200","管理员不可以转换身份");
        }else {
            if ("ROLE_DELIVERER".equals(user.getRole())){
                user.setRole("ROLE_RECEIVER");
                userMapper.updateById(user);
            }else {
                user.setRole("ROLE_DELIVERER");
                userMapper.updateById(user);
            }
        }
        return Result.success("转换成功");
    }


    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        roleService.removeById(id);
        return Result.success();
    }

    @PostMapping("/del/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        roleService.removeByIds(ids);
        return Result.success();
    }

    @AuthAccess
    @GetMapping
    public Result findAll() {
        return Result.success(roleService.list());
    }

    @GetMapping("/{id}")
    public Result findOne(@PathVariable Integer id) {
        return Result.success(roleService.getById(id));
    }

    @GetMapping("/page")
    public Result findPage(@RequestParam String name,
                           @RequestParam Integer pageNum,
                           @RequestParam Integer pageSize) {
        QueryWrapper<Role> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("name", name);
        queryWrapper.orderByDesc("id");
        return Result.success(roleService.page(new Page<>(pageNum, pageSize), queryWrapper));
    }

    /**
     * 绑定角色和菜单的关系
     * @param roleId 角色id
     * @param menuIds 菜单id数组
     * @return
     */
    @PostMapping("/roleMenu/{roleId}")
    public Result roleMenu(@PathVariable Integer roleId, @RequestBody List<Integer> menuIds) {
        roleService.setRoleMenu(roleId, menuIds);
        return Result.success();
    }

    @GetMapping("/roleMenu/{roleId}")
    public Result getRoleMenu(@PathVariable Integer roleId) {
        return Result.success( roleService.getRoleMenu(roleId));
    }
}


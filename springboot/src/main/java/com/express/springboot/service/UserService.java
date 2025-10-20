package com.express.springboot.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.express.springboot.controller.dto.UserDTO;
import com.express.springboot.entity.User;

/**
 * <p>
 * 用户信息表 服务类
 * </p>
 */
public interface UserService extends IService<User> {
    Boolean addUser(User user);
    Boolean updateUser(User user);
    UserDTO login(UserDTO userDTO);
    User register(UserDTO userDTO);

}

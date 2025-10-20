package com.express.springboot.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.express.springboot.controller.dto.UserDTO;
import com.express.springboot.entity.User;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 用户信息表 Mapper 接口
 * </p>
 */
public interface UserMapper extends BaseMapper<User> {

    Integer selectAll(String username);

    @Select("select email from sys_user where username = #{username}")
    UserDTO code(@Param("username")String username);

}

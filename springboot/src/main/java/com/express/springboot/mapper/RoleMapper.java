package com.express.springboot.mapper;

import com.express.springboot.entity.Role;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * <p>
 *  Mapper 接口
 * </p>
 */
public interface RoleMapper extends BaseMapper<Role> {

    @Select("select id from sys_role where sign = #{sign}")
    Integer selectBySign(@Param("sign") String sign);

    //select id from sys_role where sign =1
}

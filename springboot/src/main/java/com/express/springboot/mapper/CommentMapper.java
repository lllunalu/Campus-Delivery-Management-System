package com.express.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.express.springboot.entity.Comment;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 */
public interface CommentMapper extends BaseMapper<Comment> {

    @Select("select c.*,u.nickname,u.avatar_url from t_comment c left join sys_user u on c.user_id = u.id " +
            "where c.orders_id = #{ordersId} order by id desc")
    List<Comment> findCommentDetail(@Param("ordersId") Integer ordersId);

}




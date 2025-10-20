package com.express.springboot.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.express.springboot.entity.Comment;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 */
public interface CommentService extends IService<Comment> {

    List<Comment> findCommentDetail(Integer ordersId);
}

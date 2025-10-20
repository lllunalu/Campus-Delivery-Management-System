package com.express.springboot.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.express.springboot.entity.Notice;
import com.express.springboot.entity.Problem;
import com.express.springboot.mapper.NoticeMapper;
import com.express.springboot.mapper.ProblemMapper;
import com.express.springboot.service.NoticeService;
import com.express.springboot.service.ProblemService;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 */
@Service
public class NoticeServiceImpl extends ServiceImpl<NoticeMapper, Notice> implements NoticeService {

}

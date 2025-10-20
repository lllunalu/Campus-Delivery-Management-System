package com.express.springboot.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.express.springboot.entity.Introduce;
import com.express.springboot.entity.Notice;
import com.express.springboot.mapper.IntroduceMapper;
import com.express.springboot.mapper.NoticeMapper;
import com.express.springboot.service.IntroduceService;
import com.express.springboot.service.NoticeService;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 */
@Service
public class IntroduceServiceImpl extends ServiceImpl<IntroduceMapper, Introduce> implements IntroduceService {

}

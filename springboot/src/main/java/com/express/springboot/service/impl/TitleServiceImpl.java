package com.express.springboot.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.express.springboot.entity.Orders;
import com.express.springboot.entity.Title;
import com.express.springboot.mapper.OrdersMapper;
import com.express.springboot.mapper.TitleMapper;
import com.express.springboot.service.IOrdersService;
import com.express.springboot.service.TitleService;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 */
@Service
public class TitleServiceImpl extends ServiceImpl<TitleMapper, Title> implements TitleService {

}

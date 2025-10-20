package com.express.springboot.service.impl;

import com.express.springboot.entity.Sign;
import com.express.springboot.mapper.SignMapper;
import com.express.springboot.service.SignService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 */
@Service
public class SignServiceImpl extends ServiceImpl<SignMapper, Sign> implements SignService {

}

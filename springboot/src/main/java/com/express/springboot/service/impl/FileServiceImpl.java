package com.express.springboot.service.impl;

import com.express.springboot.entity.Files;
import com.express.springboot.mapper.FileMapper;
import com.express.springboot.service.FileService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 */
@Service
public class FileServiceImpl extends ServiceImpl<FileMapper, Files> implements FileService {

}

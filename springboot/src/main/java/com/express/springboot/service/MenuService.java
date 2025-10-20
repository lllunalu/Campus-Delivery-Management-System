package com.express.springboot.service;

import com.express.springboot.entity.Menu;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 */
public interface MenuService extends IService<Menu> {
    List<Menu> findMenus(String name);
}

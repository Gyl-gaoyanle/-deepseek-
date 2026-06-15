package com.gym.servicce.impl;

import com.gym.mapper.AdminMapper;
import com.gym.pojo.Admin;
import com.gym.servicce.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


//Service的实例类
@Service
public class AdminServiceImpl implements AdminService {

//  @Autowired 直接应用于类的成员变量上。Spring 容器会自动为这些变量找到与其类型匹配的 Bean 实例，并进行注入。
    @Autowired
    private AdminMapper adminMapper;
//  查询账号和密码是否存在
    @Override
    public Admin adminLogin(Admin admin) {
        return adminMapper.selectByAccountAndPassword(admin);
    }
}

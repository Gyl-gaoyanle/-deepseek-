package com.gym.servicce;

import com.gym.pojo.Admin;

public interface AdminService {
//    登录方法(传入账户信息并验证账号)
    Admin adminLogin(Admin admin);
}

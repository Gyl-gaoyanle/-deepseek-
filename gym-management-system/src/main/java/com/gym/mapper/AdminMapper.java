package com.gym.mapper;

import com.gym.pojo.Admin;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AdminMapper {
//    查询是否有admin这个账号
    Admin selectByAccountAndPassword(Admin admin);
}

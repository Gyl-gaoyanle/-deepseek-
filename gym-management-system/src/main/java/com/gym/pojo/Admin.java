package com.gym.pojo;

import lombok.Data;
//@Data可以帮我们实现get/set方法,这个是引用了pom依赖的lombok
@Data
public class Admin {
    private Integer adminAccount;
    private String adminPassword;
}

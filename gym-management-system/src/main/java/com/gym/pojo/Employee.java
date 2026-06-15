package com.gym.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
//员工
@Data//生成get/set方法
@NoArgsConstructor//生成无参构造
@AllArgsConstructor//生成有参构造
public class Employee {

    private Integer employeeAccount;
    private String employeeName;
    private String employeeGender;
    private Integer employeeAge;
    private String entryTime;
    private String staff;
    private String employeeMessage;
}
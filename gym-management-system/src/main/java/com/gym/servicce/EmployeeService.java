package com.gym.servicce;

import com.gym.pojo.Employee;

import java.util.List;

public interface EmployeeService {
    Integer selectTotalCount();
    List<Employee> findAll();
    Boolean insertEmployee(Employee employee);
    Boolean deleteByEmployee(Integer employeeAccount);
    Boolean updateMemberByEmployeeAccount(Employee employee);
    List<Employee> selectByEmployeeAccount(Integer employeeAccount);
}

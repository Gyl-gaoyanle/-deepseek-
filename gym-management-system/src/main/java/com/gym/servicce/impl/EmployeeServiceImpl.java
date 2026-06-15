package com.gym.servicce.impl;

import com.gym.mapper.EmployeeMapper;
import com.gym.pojo.Employee;
import com.gym.servicce.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeMapper employeeMapper;
    //查询员工数量
    @Override
    public Integer selectTotalCount() {
        return employeeMapper.selectTotalCount();
    }
    //查询所有员工信息
    @Override
    public List<Employee> findAll() {
        return employeeMapper.findAll();
    }
//添加新员工
    @Override
    public Boolean insertEmployee(Employee employee) {
        return employeeMapper.insertEmployee(employee);
    }
//删除员工  根据账号
    @Override
    public Boolean deleteByEmployee(Integer employeeAccount) {
        return employeeMapper.deleteByEmployee(employeeAccount);
    }
//修改员工  根据账号
    @Override
    public Boolean updateMemberByEmployeeAccount(Employee employee) {
        return employeeMapper.updateMemberByEmployeeAccount(employee);
    }
//查询员工  根据账号
    @Override
    public List<Employee> selectByEmployeeAccount(Integer employeeAccount) {
        return employeeMapper.selectByEmployeeAccount(employeeAccount);
    }
}

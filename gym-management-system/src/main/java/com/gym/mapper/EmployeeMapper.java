package com.gym.mapper;

import com.gym.pojo.Employee;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmployeeMapper {
    //查询多少个员工
    Integer selectTotalCount();
    //查询所有员工信息
    List<Employee> findAll();
    //新增员工  用boolean类型如果添加草稿返回ture,失败返回false
    Boolean insertEmployee(Employee employee);
    //删除员工  根据当前员工账号删除
    Boolean deleteByEmployee(Integer employeeAccount);
    //修改员工  根据当前员工账号删除
    Boolean updateMemberByEmployeeAccount(Employee employee);
    //根据账号查询所有员工信息
    List<Employee> selectByEmployeeAccount(Integer employeeAccount);

}

package com.gym.controller;

import com.gym.pojo.Employee;
import com.gym.servicce.EmployeeService;
import org.apache.ibatis.annotations.Update;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/api/employee")
public class ApiEmployeeController {

    @Autowired
    private EmployeeService employeeService;

    //查询数据
    @GetMapping("/selEmployee")
    public Map<String,Object> selectEmployee(){
        List<Employee> employeeList = employeeService.findAll();
        HashMap<String,Object> resp = new HashMap<>();
        resp.put("success",true);
        resp.put("employeeList",employeeList);
        return resp;
    }

    //新增数据
    @PostMapping("/addEmployee")
    public ResponseEntity<Map<String,Object>> addEmployee(Employee employee){
        //随机账号
        Random random = new Random();
        String account1 = "1010";
        for (int i = 0; i < 5; i++) {
            account1 += random.nextInt(10);
        }
        //强转
        int account = Integer.parseInt(account1);
        //当前时间生成
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String nowDay = simpleDateFormat.format(date);

        employee.setEmployeeAccount(account);
        employee.setEntryTime(nowDay);
        //把刚刚生成的信息交给service层
        employeeService.insertEmployee(employee);

        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success",true);

        return ResponseEntity.ok(resp);

    }

    //删除员工 根据账号 我们也可以用@PostMapping效果一样,但是不规范
    @DeleteMapping("/delEmployee")
    public ResponseEntity<Map<String,Object>> deleteByEmployee(Integer employeeAccount){
        employeeService.deleteByEmployee(employeeAccount);
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success",true);
        return ResponseEntity.ok(resp);
    }

    //修改员工 根据账号 我们也可以用@PostMapping效果一样,但是不规范
    @PutMapping("/updateEmployee")
    public ResponseEntity<Map<String,Object>> updateEmployee(Employee employee){
        employeeService.updateMemberByEmployeeAccount(employee);
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success",true);
        return ResponseEntity.ok(resp);
    }

    //查询数据 根据账号
    @GetMapping("/toUpdateEmployee")
    public Map<String,Object> toUpdateEmployee(Integer employeeAccount){
        List<Employee> employeeList = employeeService.selectByEmployeeAccount(employeeAccount);
        HashMap<String,Object> resp = new HashMap<>();
        resp.put("success",true);
        resp.put("employeeList",employeeList);
        return resp;
    }

}


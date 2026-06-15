package com.gym.controller;

import com.gym.pojo.Admin;
import com.gym.pojo.Member;
import com.gym.servicce.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiLoginContorller {

    private static final String SESSION_ADMIN = "admin";
    private static final String SESSION_MEMBER = "member";

    private final AdminService adminService;
    private final EmployeeService employeeService;
    private final EquipmentService equipmentService;
    private final MemberService memberService;
    private final CourseService courseService;

    public ApiLoginContorller(AdminService adminService, EmployeeService employeeService,
                                EquipmentService equipmentService, MemberService memberService,
                                CourseService courseService) {
        this.adminService = adminService;
        this.employeeService = employeeService;
        this.equipmentService = equipmentService;
        this.memberService = memberService;
        this.courseService = courseService;
    }

    @PostMapping("/adminLogin")
    public ResponseEntity<Map<String, Object>> adminLogin(Admin admin, HttpSession session) {
        Admin loginIn = adminService.adminLogin(admin);
        if (loginIn == null) {
            return unauthorized("账号或密码有误");
        }
        session.removeAttribute(SESSION_MEMBER);
        putAdminMainDataInSession(session, loginIn);
        return ResponseEntity.ok(singleSuccess());
    }

    @PostMapping("/memberLogin")
    public ResponseEntity<Map<String, Object>> memberLogin(Member member, HttpSession session) {
        Member loginIn = memberService.memberLogin(member);
        if (loginIn == null) {
            return unauthorized("账号或密码有误");
        }
        session.removeAttribute(SESSION_ADMIN);
        session.setAttribute(SESSION_MEMBER, loginIn);
        Map<String, Object> body = singleSuccess();
        body.put("memberAccount", loginIn.getMemberAccount());
        body.put("memberName", loginIn.getMemberName());
        return ResponseEntity.ok(body);
    }

    @GetMapping("/toAdminMain")
    public ResponseEntity<Map<String, Object>> toAdminMain(HttpSession session) {
        if (session.getAttribute(SESSION_ADMIN) == null) {
            return unauthorized("请先登录管理员账号");
        }
        Map<String, Object> body = new HashMap<>();
        body.put("success", true);
        body.put("memberTotal", session.getAttribute("memberTotal"));
        body.put("employeeTotal", session.getAttribute("employeeTotal"));
        body.put("equipmentTotal", session.getAttribute("equipmentTotal"));
        body.put("courseTotal", session.getAttribute("courseTotal"));
        body.put("humanTotal", session.getAttribute("humanTotal"));
        return ResponseEntity.ok(body);
    }

    @GetMapping("/toMemberMain")
    public ResponseEntity<Map<String, Object>> toMemberMain(HttpSession session) {
        Member member = (Member) session.getAttribute(SESSION_MEMBER);
        if (member == null) {
            return unauthorized("请先登录会员账号");
        }
        Member fresh = memberService.selectByAccount(member.getMemberAccount());
        Map<String, Object> body = new HashMap<>();
        body.put("success", true);
        body.put("member", fresh);
        return ResponseEntity.ok(body);
    }

    @PostMapping("/logout")
    public Map<String, Object> logout(HttpSession session) {
        session.invalidate();
        return singleSuccess();
    }

    private static Map<String, Object> singleSuccess() {
        Map<String, Object> m = new HashMap<>(2);
        m.put("success", true);
        return m;
    }

    private static ResponseEntity<Map<String, Object>> unauthorized(String message) {
        Map<String, Object> m = new HashMap<>(4);
        m.put("success", false);
        m.put("message", message);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(m);
    }

    private void putAdminMainDataInSession(HttpSession session, Admin admin) {
        session.setAttribute(SESSION_ADMIN, admin);
        Integer memberTotal = memberService.selectTotalCount();
        Integer employeeTotal = employeeService.selectTotalCount();
        Integer equipmentTotal = equipmentService.selectTotalCount();
        Integer courseTotal = courseService.selectTotalCount();
        int humanTotal = memberTotal + employeeTotal;
        session.setAttribute("memberTotal", memberTotal);
        session.setAttribute("employeeTotal", employeeTotal);
        session.setAttribute("equipmentTotal", equipmentTotal);
        session.setAttribute("courseTotal", courseTotal);
        session.setAttribute("humanTotal", humanTotal);
    }
}

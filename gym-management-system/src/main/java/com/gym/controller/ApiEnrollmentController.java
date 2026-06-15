package com.gym.controller;

import com.gym.pojo.Enrollment;
import com.gym.pojo.Member;
import com.gym.servicce.EnrollmentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/enrollment")
public class ApiEnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @GetMapping("/selEnrollment")
    public Map<String, Object> selectEnrollment() {
        List<Enrollment> enrollmentList = enrollmentService.findAll();
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        resp.put("enrollmentList", enrollmentList);
        return resp;
    }

    @GetMapping("/myEnrollment")
    public ResponseEntity<Map<String, Object>> myEnrollment(HttpSession session) {
        Member member = (Member) session.getAttribute("member");
        if (member == null) {
            return unauthorized("请先登录会员账号");
        }
        List<Enrollment> enrollmentList = enrollmentService.findByMemberAccount(member.getMemberAccount());
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        resp.put("enrollmentList", enrollmentList);
        return ResponseEntity.ok(resp);
    }

    @PostMapping("/enroll")
    public ResponseEntity<Map<String, Object>> enroll(Integer courseId, HttpSession session) {
        Member member = (Member) session.getAttribute("member");
        if (member == null) {
            return unauthorized("请先登录会员账号");
        }
        try {
            Enrollment enrollment = enrollmentService.enroll(member.getMemberAccount(), courseId);
            HashMap<String, Object> resp = new HashMap<>();
            resp.put("success", true);
            resp.put("enrollment", enrollment);
            return ResponseEntity.ok(resp);
        } catch (IllegalArgumentException | IllegalStateException e) {
            HashMap<String, Object> resp = new HashMap<>();
            resp.put("success", false);
            resp.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(resp);
        }
    }

    @PutMapping("/cancelEnrollment")
    public ResponseEntity<Map<String, Object>> cancelEnrollment(Integer orderId) {
        enrollmentService.cancelOrder(orderId);
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        return ResponseEntity.ok(resp);
    }

    private static ResponseEntity<Map<String, Object>> unauthorized(String message) {
        Map<String, Object> m = new HashMap<>(4);
        m.put("success", false);
        m.put("message", message);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(m);
    }
}

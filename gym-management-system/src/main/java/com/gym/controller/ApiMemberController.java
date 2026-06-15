package com.gym.controller;

import com.gym.pojo.Member;
import com.gym.servicce.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/api/member")
public class ApiMemberController {

    @Autowired
    private MemberService memberService;

    @GetMapping("/selMember")
    public Map<String, Object> selectMember() {
        List<Member> memberList = memberService.findAll();
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        resp.put("memberList", memberList);
        return resp;
    }

    @PostMapping("/addMember")
    public ResponseEntity<Map<String, Object>> addMember(Member member) {
        Random random = new Random();
        String accountStr = "2001";
        for (int i = 0; i < 4; i++) {
            accountStr += random.nextInt(10);
        }
        member.setMemberAccount(Integer.parseInt(accountStr));
        if (member.getMemberPassword() == null || member.getMemberPassword().isEmpty()) {
            member.setMemberPassword("123456");
        }
        Date date = new Date();
        member.setCardTime(new SimpleDateFormat("yyyy-MM-dd").format(date));
        if (member.getCardNextClass() == null) {
            member.setCardNextClass(30);
        }
        memberService.insertMember(member);
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        resp.put("memberAccount", member.getMemberAccount());
        return ResponseEntity.ok(resp);
    }

    @DeleteMapping("/delMember")
    public ResponseEntity<Map<String, Object>> deleteMember(Integer memberAccount) {
        memberService.deleteByAccount(memberAccount);
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        return ResponseEntity.ok(resp);
    }

    @PutMapping("/updateMember")
    public ResponseEntity<Map<String, Object>> updateMember(Member member) {
        memberService.updateMember(member);
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/toUpdateMember")
    public Map<String, Object> toUpdateMember(Integer memberAccount) {
        Member member = memberService.selectByAccount(memberAccount);
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        resp.put("member", member);
        return resp;
    }

    @PutMapping("/updateProfile")
    public ResponseEntity<Map<String, Object>> updateProfile(Member member) {
        memberService.updateMember(member);
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        return ResponseEntity.ok(resp);
    }
}

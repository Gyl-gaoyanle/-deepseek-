package com.gym.servicce.impl;

import com.gym.mapper.MemberMapper;
import com.gym.pojo.Member;
import com.gym.servicce.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberServiceImpl implements MemberService {

    @Autowired
    private MemberMapper memberMapper;

    @Override
    public Integer selectTotalCount() {
        return memberMapper.selectTotalCount();
    }

    @Override
    public List<Member> findAll() {
        return memberMapper.findAll();
    }

    @Override
    public Member selectByAccount(Integer memberAccount) {
        return memberMapper.selectByAccount(memberAccount);
    }

    @Override
    public Member memberLogin(Member member) {
        return memberMapper.selectByAccountAndPassword(member);
    }

    @Override
    public Boolean insertMember(Member member) {
        return memberMapper.insertMember(member);
    }

    @Override
    public Boolean deleteByAccount(Integer memberAccount) {
        return memberMapper.deleteByAccount(memberAccount);
    }

    @Override
    public Boolean updateMember(Member member) {
        return memberMapper.updateMember(member);
    }
}

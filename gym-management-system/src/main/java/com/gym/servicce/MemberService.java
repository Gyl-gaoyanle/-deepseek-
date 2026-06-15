package com.gym.servicce;

import com.gym.pojo.Member;

import java.util.List;

public interface MemberService {

    Integer selectTotalCount();

    List<Member> findAll();

    Member selectByAccount(Integer memberAccount);

    Member memberLogin(Member member);

    Boolean insertMember(Member member);

    Boolean deleteByAccount(Integer memberAccount);

    Boolean updateMember(Member member);
}

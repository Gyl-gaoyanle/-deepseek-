package com.gym.mapper;

import com.gym.pojo.Member;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MemberMapper {

    Integer selectTotalCount();

    List<Member> findAll();

    Member selectByAccount(Integer memberAccount);

    Member selectByAccountAndPassword(Member member);

    Boolean insertMember(Member member);

    Boolean deleteByAccount(Integer memberAccount);

    Boolean updateMember(Member member);
}

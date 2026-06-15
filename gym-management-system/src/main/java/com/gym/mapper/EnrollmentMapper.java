package com.gym.mapper;

import com.gym.pojo.Enrollment;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EnrollmentMapper {

    List<Enrollment> findAll();

    List<Enrollment> findByMemberAccount(Integer memberAccount);

    Enrollment selectById(Integer orderId);

    Enrollment selectByMemberAndCourse(Integer memberAccount, Integer courseId);

    Boolean insertEnrollment(Enrollment enrollment);

    Boolean updateStatus(Integer orderId, String orderStatus);

    Boolean deleteById(Integer orderId);
}

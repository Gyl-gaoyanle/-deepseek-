package com.gym.servicce;

import com.gym.pojo.Enrollment;

import java.util.List;

public interface EnrollmentService {

    List<Enrollment> findAll();

    List<Enrollment> findByMemberAccount(Integer memberAccount);

    Enrollment enroll(Integer memberAccount, Integer courseId);

    Boolean cancelOrder(Integer orderId);
}

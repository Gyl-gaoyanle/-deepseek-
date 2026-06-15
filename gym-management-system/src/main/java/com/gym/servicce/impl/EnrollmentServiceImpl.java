package com.gym.servicce.impl;

import com.gym.mapper.CourseMapper;
import com.gym.mapper.EnrollmentMapper;
import com.gym.pojo.Course;
import com.gym.pojo.Enrollment;
import com.gym.servicce.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    @Autowired
    private EnrollmentMapper enrollmentMapper;

    @Autowired
    private CourseMapper courseMapper;

    @Override
    public List<Enrollment> findAll() {
        return enrollmentMapper.findAll();
    }

    @Override
    public List<Enrollment> findByMemberAccount(Integer memberAccount) {
        return enrollmentMapper.findByMemberAccount(memberAccount);
    }

    @Override
    @Transactional
    public Enrollment enroll(Integer memberAccount, Integer courseId) {
        Course course = courseMapper.selectById(courseId);
        if (course == null) {
            throw new IllegalArgumentException("课程不存在");
        }
        if (!"开放".equals(course.getCourseStatus())) {
            throw new IllegalStateException("课程当前不可报名");
        }
        if (course.getEnrolledCount() >= course.getMaxCapacity()) {
            throw new IllegalStateException("课程名额已满");
        }
        Enrollment existing = enrollmentMapper.selectByMemberAndCourse(memberAccount, courseId);
        if (existing != null) {
            throw new IllegalStateException("您已报名该课程");
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setMemberAccount(memberAccount);
        enrollment.setCourseId(courseId);
        enrollment.setEnrollTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        enrollment.setOrderStatus("已报名");
        enrollmentMapper.insertEnrollment(enrollment);
        courseMapper.incrementEnrolledCount(courseId);
        return enrollmentMapper.selectById(enrollment.getOrderId());
    }

    @Override
    @Transactional
    public Boolean cancelOrder(Integer orderId) {
        Enrollment enrollment = enrollmentMapper.selectById(orderId);
        if (enrollment == null) {
            return false;
        }
        if ("已取消".equals(enrollment.getOrderStatus())) {
            return true;
        }
        enrollmentMapper.updateStatus(orderId, "已取消");
        courseMapper.decrementEnrolledCount(enrollment.getCourseId());
        return true;
    }
}

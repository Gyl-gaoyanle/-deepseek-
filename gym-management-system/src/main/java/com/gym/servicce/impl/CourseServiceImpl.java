package com.gym.servicce.impl;

import com.gym.mapper.CourseMapper;
import com.gym.pojo.Course;
import com.gym.servicce.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseMapper courseMapper;

    @Override
    public Integer selectTotalCount() {
        return courseMapper.selectTotalCount();
    }

    @Override
    public List<Course> findAll() {
        return courseMapper.findAll();
    }

    @Override
    public Course selectById(Integer courseId) {
        return courseMapper.selectById(courseId);
    }

    @Override
    public Boolean insertCourse(Course course) {
        if (course.getEnrolledCount() == null) {
            course.setEnrolledCount(0);
        }
        if (course.getCourseStatus() == null || course.getCourseStatus().isEmpty()) {
            course.setCourseStatus("开放");
        }
        return courseMapper.insertCourse(course);
    }

    @Override
    public Boolean deleteById(Integer courseId) {
        return courseMapper.deleteById(courseId);
    }

    @Override
    public Boolean updateCourse(Course course) {
        return courseMapper.updateCourse(course);
    }
}

package com.gym.servicce;

import com.gym.pojo.Course;

import java.util.List;

public interface CourseService {

    Integer selectTotalCount();

    List<Course> findAll();

    Course selectById(Integer courseId);

    Boolean insertCourse(Course course);

    Boolean deleteById(Integer courseId);

    Boolean updateCourse(Course course);
}

package com.gym.mapper;

import com.gym.pojo.Course;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CourseMapper {

    Integer selectTotalCount();

    List<Course> findAll();

    Course selectById(Integer courseId);

    Boolean insertCourse(Course course);

    Boolean deleteById(Integer courseId);

    Boolean updateCourse(Course course);

    Boolean incrementEnrolledCount(Integer courseId);

    Boolean decrementEnrolledCount(Integer courseId);
}

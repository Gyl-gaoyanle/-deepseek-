package com.gym.controller;

import com.gym.pojo.Course;
import com.gym.servicce.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/course")
public class ApiCourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping("/selCourse")
    public Map<String, Object> selectCourse() {
        List<Course> courseList = courseService.findAll();
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        resp.put("courseList", courseList);
        return resp;
    }

    @PostMapping("/addCourse")
    public ResponseEntity<Map<String, Object>> addCourse(Course course) {
        courseService.insertCourse(course);
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        return ResponseEntity.ok(resp);
    }

    @DeleteMapping("/delCourse")
    public ResponseEntity<Map<String, Object>> deleteCourse(Integer courseId) {
        courseService.deleteById(courseId);
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        return ResponseEntity.ok(resp);
    }

    @PutMapping("/updateCourse")
    public ResponseEntity<Map<String, Object>> updateCourse(Course course) {
        courseService.updateCourse(course);
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/toUpdateCourse")
    public Map<String, Object> toUpdateCourse(Integer courseId) {
        Course course = courseService.selectById(courseId);
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        resp.put("course", course);
        return resp;
    }
}

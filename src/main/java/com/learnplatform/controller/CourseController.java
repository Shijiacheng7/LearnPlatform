package com.learnplatform.controller;

import com.learnplatform.entity.Course;
import com.learnplatform.service.CourseService;
import com.learnplatform.util.ResultUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 课程控制器
 */
@RestController
@RequestMapping("/course")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @PostMapping("/add")
    public ResultUtil addCourse(@RequestBody Course course) {
        boolean save = courseService.save(course);
        return save ? ResultUtil.success().data("courseId", course.getId()) : ResultUtil.error();
    }

    @GetMapping("/teacher/{teacherId}")
    public ResultUtil getCourseByTeacherId(@PathVariable Long teacherId) {
        List<Course> courseList = courseService.getCourseByTeacherId(teacherId);
        return ResultUtil.success().data("courseList", courseList);
    }

    @GetMapping("/{id}")
    public ResultUtil getCourseById(@PathVariable Long id) {
        Course course = courseService.getById(id);
        return ResultUtil.success().data("course", course);
    }
}

package com.learnplatform.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.learnplatform.entity.Course;

import java.util.List;

public interface CourseService extends IService<Course> {
    List<Course> getCourseByTeacherId(Long teacherId);
}

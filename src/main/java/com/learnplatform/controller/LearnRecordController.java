package com.learnplatform.controller;

import com.learnplatform.entity.LearnRecord;
import com.learnplatform.service.LearnRecordService;
import com.learnplatform.util.ResultUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 学习记录控制器
 */
@RestController
@RequestMapping("/learnRecord")
public class LearnRecordController {

    @Autowired
    private LearnRecordService learnRecordService;

    @PostMapping("/updateProgress")
    public ResultUtil updateProgress(@RequestBody LearnRecord learnRecord) {
        boolean update = learnRecordService.updateById(learnRecord);
        return update ? ResultUtil.success() : ResultUtil.error();
    }

    @GetMapping("/course/{courseId}")
    public ResultUtil getLearnRecordByCourseId(@PathVariable Long courseId) {
        List<LearnRecord> recordList = learnRecordService.getLearnRecordByCourseId(courseId);
        return ResultUtil.success().data("recordList", recordList);
    }
}

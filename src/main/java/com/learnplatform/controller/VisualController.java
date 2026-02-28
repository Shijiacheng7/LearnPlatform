package com.learnplatform.controller;

import com.learnplatform.entity.LearnRecord;
import com.learnplatform.entity.Resource;
import com.learnplatform.service.LearnRecordService;
import com.learnplatform.service.ResourceService;
import com.learnplatform.util.ResultUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 数据可视化控制器
 */
@RestController
@RequestMapping("/visual")
public class VisualController {

    @Autowired
    private LearnRecordService learnRecordService;

    @Autowired
    private ResourceService resourceService;

    @GetMapping("/learnProgress")
    public ResultUtil getLearnProgress(@RequestParam Long courseId) {
        List<LearnRecord> recordList = learnRecordService.getLearnRecordByCourseId(courseId);

        StringBuilder xAxis = new StringBuilder();
        StringBuilder yAxis = new StringBuilder();
        for (LearnRecord record : recordList) {
            xAxis.append(record.getStudentId()).append(",");
            yAxis.append(record.getLearnProgress()).append(",");
        }

        return ResultUtil.success()
                .data("xAxis", xAxis.toString().replaceAll(",$", ""))
                .data("yAxis", yAxis.toString().replaceAll(",$", ""));
    }

    @GetMapping("/resourceView")
    public ResultUtil getResourceView() {
        List<Resource> resourceList = resourceService.getResourceViewTop10();

        StringBuilder name = new StringBuilder();
        StringBuilder count = new StringBuilder();
        for (Resource resource : resourceList) {
            name.append(resource.getResourceName()).append(",");
            count.append(resource.getViewCount()).append(",");
        }

        return ResultUtil.success()
                .data("name", name.toString().replaceAll(",$", ""))
                .data("count", count.toString().replaceAll(",$", ""));
    }
}

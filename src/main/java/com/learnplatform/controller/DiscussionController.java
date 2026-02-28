package com.learnplatform.controller;

import com.learnplatform.entity.Discussion;
import com.learnplatform.service.DiscussionService;
import com.learnplatform.util.ResultUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 讨论区控制器
 */
@RestController
@RequestMapping("/discussion")
public class DiscussionController {

    @Autowired
    private DiscussionService discussionService;

    @PostMapping("/add")
    public ResultUtil addDiscussion(@RequestBody Discussion discussion) {
        boolean save = discussionService.save(discussion);
        return save ? ResultUtil.success().data("discussionId", discussion.getId()) : ResultUtil.error();
    }

    @GetMapping("/course/{courseId}")
    public ResultUtil getDiscussionByCourseId(@PathVariable Long courseId) {
        List<Discussion> discussionList = discussionService.getDiscussionByCourseId(courseId);
        return ResultUtil.success().data("discussionList", discussionList);
    }
}

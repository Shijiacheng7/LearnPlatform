package com.learnplatform.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.learnplatform.entity.Discussion;

import java.util.List;

public interface DiscussionService extends IService<Discussion> {
    List<Discussion> getDiscussionByCourseId(Long courseId);
}

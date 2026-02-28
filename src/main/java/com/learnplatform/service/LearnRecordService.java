package com.learnplatform.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.learnplatform.entity.LearnRecord;

import java.util.List;

public interface LearnRecordService extends IService<LearnRecord> {
    List<LearnRecord> getLearnRecordByCourseId(Long courseId);
}

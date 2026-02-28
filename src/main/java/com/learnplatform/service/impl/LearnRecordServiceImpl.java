package com.learnplatform.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.learnplatform.entity.LearnRecord;
import com.learnplatform.mapper.LearnRecordMapper;
import com.learnplatform.service.LearnRecordService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LearnRecordServiceImpl extends ServiceImpl<LearnRecordMapper, LearnRecord> implements LearnRecordService {

    @Override
    public List<LearnRecord> getLearnRecordByCourseId(Long courseId) {
        LambdaQueryWrapper<LearnRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(LearnRecord::getCourseId, courseId);
        return this.baseMapper.selectList(wrapper);
    }
}

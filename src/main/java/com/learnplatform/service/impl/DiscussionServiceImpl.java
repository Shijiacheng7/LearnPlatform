package com.learnplatform.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.learnplatform.entity.Discussion;
import com.learnplatform.mapper.DiscussionMapper;
import com.learnplatform.service.DiscussionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DiscussionServiceImpl extends ServiceImpl<DiscussionMapper, Discussion> implements DiscussionService {

    @Override
    public List<Discussion> getDiscussionByCourseId(Long courseId) {
        LambdaQueryWrapper<Discussion> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Discussion::getCourseId, courseId)
                .orderByDesc(Discussion::getCreateTime);
        return this.baseMapper.selectList(wrapper);
    }
}

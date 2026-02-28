package com.learnplatform.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.learnplatform.entity.LearnRecord;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LearnRecordMapper extends BaseMapper<LearnRecord> {
}

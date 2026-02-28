package com.learnplatform.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.learnplatform.entity.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ResourceService extends IService<Resource> {
    String uploadResource(MultipartFile file, Long courseId, Integer resourceType, Long uploadUserId) throws Exception;

    List<Resource> getResourceViewTop10();
}

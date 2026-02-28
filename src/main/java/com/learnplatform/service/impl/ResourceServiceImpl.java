package com.learnplatform.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.learnplatform.entity.Resource;
import com.learnplatform.mapper.ResourceMapper;
import com.learnplatform.service.ResourceService;
import com.learnplatform.util.AliOssUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class ResourceServiceImpl extends ServiceImpl<ResourceMapper, Resource> implements ResourceService {

    @Autowired
    private AliOssUtil aliOssUtil;

    @Override
    public String uploadResource(MultipartFile file, Long courseId, Integer resourceType, Long uploadUserId) throws Exception {
        // 上传到OSS
        String ossUrl = aliOssUtil.upload(file);

        // 保存到数据库
        Resource resource = new Resource();
        resource.setResourceName(file.getOriginalFilename());
        resource.setCourseId(courseId);
        resource.setResourceType(resourceType);
        resource.setOssUrl(ossUrl);
        resource.setUploadUserId(uploadUserId);
        this.save(resource);

        return ossUrl;
    }

    @Override
    public List<Resource> getResourceViewTop10() {
        return this.baseMapper.selectResourceViewTop10();
    }
}

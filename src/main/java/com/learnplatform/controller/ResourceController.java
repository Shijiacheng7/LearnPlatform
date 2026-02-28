package com.learnplatform.controller;

import com.learnplatform.service.ResourceService;
import com.learnplatform.util.ResultUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * 资源控制器
 */
@RestController
@RequestMapping("/resource")
public class ResourceController {

    @Autowired
    private ResourceService resourceService;

    @PostMapping("/upload")
    public ResultUtil upload(
            @RequestParam MultipartFile file,
            @RequestParam Long courseId,
            @RequestParam Integer resourceType,
            @RequestParam Long uploadUserId) {
        try {
            String ossUrl = resourceService.uploadResource(file, courseId, resourceType, uploadUserId);
            return ResultUtil.success().data("ossUrl", ossUrl);
        } catch (Exception e) {
            return ResultUtil.exception("上传失败：" + e.getMessage());
        }
    }

    @GetMapping("/viewTop10")
    public ResultUtil getResourceViewTop10() {
        return ResultUtil.success().data("resourceList", resourceService.getResourceViewTop10());
    }
}

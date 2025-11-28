package com.ruoyi.dec.controller;

import com.ruoyi.common.core.domain.R;
import com.ruoyi.dec.service.IFileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/files")
public class FileUploadController {

    @Autowired
    private IFileStorageService fileStorageService;

    @PostMapping("/upload")
    public R<Map<String, String>> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            // 检查文件是否为空
            if (file.isEmpty()) {
                throw new RuntimeException("请选择要上传的文件");
            }

            // 存储文件
            String fileName = fileStorageService.storeFile(file);

            // 返回成功响应
            Map<String, String> response = new HashMap<>();
            response.put("code", "200");
            response.put("message", "文件上传成功");
            response.put("fileName", fileName);
            response.put("filePath", "/upload/" + fileName);

            return R.ok(response);
        } catch (Exception e) {
            throw new RuntimeException("无法上传文件:"+e.getMessage());
        }
    }
}

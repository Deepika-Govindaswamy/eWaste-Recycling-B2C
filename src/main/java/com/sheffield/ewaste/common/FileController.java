package com.sheffield.ewaste.common;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@RestController
@RequestMapping("/file")
@Tag(name = "upload file")
public class FileController {

    @Value("${file.upload.path}")
    private String uploadPath;

    @Operation(summary = "upload image")
    @PostMapping("/upload")
    public Object uploadImage(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            throw new RuntimeException("no file");
        }
        String originalFilename = file.getOriginalFilename();
        String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
        String newFileName = UUID.randomUUID().toString() + suffix;

        try {
            String projectRoot = new File("").getAbsolutePath();
            File uploadDir = new File(projectRoot + "/" + uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            File dest = new File(uploadDir, newFileName);
            file.transferTo(dest);

            return ResponseEntity.ok("/uploads/"+newFileName);
        } catch (IOException e) {
            throw new RuntimeException("no file");
        }
    }
}
// FileController.java (modify return type)
package com.dfs.metadata_service.controller;

import com.dfs.metadata_service.dto.FileUploadResponse;
import com.dfs.metadata_service.dto.FileResponse;
import com.dfs.metadata_service.entity.File;
import com.dfs.metadata_service.service.FileService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/files")
@RequiredArgsConstructor
public class FileController {

    private final FileService service;

    @PostMapping("/upload")
    public FileUploadResponse upload(@RequestParam("file") MultipartFile file) {
        return service.upload(file);
    }

    @Data
    static class UploadRequest {
        private String filename;
        private Long totalSize;
    }

    @GetMapping("/{fileId}")
    public FileResponse getFile(@PathVariable Long fileId) {
        return service.getFile(fileId);
    }

    @DeleteMapping("/{fileId}")
    public String deleteFile(@PathVariable Long fileId) {
        return service.deleteFile(fileId);
    }

    @GetMapping("/download/{fileId}")
    public ResponseEntity<byte[]> download(@PathVariable Long fileId) {
        return service.download(fileId);
    }

//    @GetMapping("/download/{fileId}")
//    public ResponseEntity<byte[]> download(@PathVariable Long fileId) {
//
//        File file = service.getFileEntity(fileId); // method that returns File entity
//        byte[] data = service.download(fileId).getBody(); // method that returns merged bytes
//
//        return ResponseEntity.ok()
//                .header(HttpHeaders.CONTENT_DISPOSITION,
//                        "attachment; filename=\"" + file.getFilename() + "\"")
//                .contentType(MediaType.APPLICATION_OCTET_STREAM)
//                .body(data);
//    }
}
// update: 2026-05-14 23:03:22.808330

// update: 2026-05-14 23:03:32.136816

// update: 2026-05-14 23:03:33.804847

// update: 2026-05-14 23:16:18.049363

// update: 2026-05-14 23:16:23.047898

// update: 2026-05-14 23:16:28.803717

// update: 2026-05-14 23:16:29.100883

// update: 2026-05-14 23:16:30.072843

// update: 2026-05-14 23:16:39.733919

// update: 2026-05-14 23:16:47.369109

// update: 2026-05-14 23:18:19.235690

// update: 2026-05-14 23:18:20.425503

// update: 2026-05-14 23:18:22.284088

// update: 2026-05-14 23:18:24.600593

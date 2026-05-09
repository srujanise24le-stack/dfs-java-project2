// ChunkController.java
package com.dfs.storage.controller;

import com.dfs.storage.service.ChunkService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.Resource;

// logging
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/chunks")
@RequiredArgsConstructor
public class ChunkController {

    private static final Logger log = LoggerFactory.getLogger(ChunkController.class);

    private final ChunkService service;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadChunk(
            @RequestParam("file") MultipartFile file,
            @RequestParam("chunkName") String chunkName) {

        log.info("📥 Upload request received for chunk: {}", chunkName);

        service.saveChunk(file, chunkName);

        return ResponseEntity.ok("Chunk uploaded successfully");
    }

    @GetMapping("/{chunkName}")
    public ResponseEntity<Resource> getChunk(@PathVariable String chunkName) {

        log.info("📤 Download request for chunk: {}", chunkName);

        Resource resource = service.getChunk(chunkName);

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=\"" + chunkName + "\"")
                .body(resource);
    }
}
// update: 2026-05-14 23:03:25.566985

// update: 2026-05-14 23:03:29.212172

// update: 2026-05-14 23:03:34.011341

// update: 2026-05-14 23:03:37.628366

// update: 2026-05-14 23:03:39.713756

// update: 2026-05-14 23:03:48.114921

// update: 2026-05-14 23:16:24.009027

// update: 2026-05-14 23:16:38.110445

// update: 2026-05-14 23:16:41.292939

// update: 2026-05-14 23:16:46.392399

// update: 2026-05-14 23:18:06.080584

// update: 2026-05-14 23:18:12.260438

// update: 2026-05-14 23:18:17.540063

// update: 2026-05-14 23:18:19.829676

// update: 2026-05-14 23:18:20.817410

// update: 2026-05-14 23:18:28.689690

// FileUploadResponse.java (updated)
package com.dfs.metadata_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class FileUploadResponse {
    private Long fileId;
    private String filename;
    private Integer totalChunks;
    private List<ChunkInfo> chunks;

    @Data
    @AllArgsConstructor
    public static class ChunkInfo {
        private Integer chunkIndex;
        private List<Long> storageNodeIds;
    }
}
// update: 2026-05-14 23:03:25.966846

// update: 2026-05-14 23:03:26.747878

// update: 2026-05-14 23:03:31.174000

// update: 2026-05-14 23:03:36.852653

// update: 2026-05-14 23:03:38.022889

// update: 2026-05-14 23:03:46.530559

// update: 2026-05-14 23:16:21.096076

// update: 2026-05-14 23:16:22.064937

// update: 2026-05-14 23:16:22.650675

// update: 2026-05-14 23:16:26.441974

// update: 2026-05-14 23:16:32.580809

// update: 2026-05-14 23:18:08.702407

// update: 2026-05-14 23:18:12.456425

// update: 2026-05-14 23:18:16.949334

// update: 2026-05-14 23:18:22.861918

// update: 2026-05-14 23:18:32.132897

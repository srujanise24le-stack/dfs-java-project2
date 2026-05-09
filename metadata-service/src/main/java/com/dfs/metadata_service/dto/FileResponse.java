// FileResponse.java
package com.dfs.metadata_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class FileResponse {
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
// update: 2026-05-14 23:03:33.397907

// update: 2026-05-14 23:03:35.883011

// update: 2026-05-14 23:03:37.052426

// update: 2026-05-14 23:03:38.831698

// update: 2026-05-14 23:03:40.703895

// update: 2026-05-14 23:03:43.096837

// update: 2026-05-14 23:03:43.692190

// update: 2026-05-14 23:16:19.131833

// update: 2026-05-14 23:16:19.911544

// update: 2026-05-14 23:16:22.451829

// update: 2026-05-14 23:16:22.850554

// update: 2026-05-14 23:16:24.308477

// update: 2026-05-14 23:16:27.641043

// update: 2026-05-14 23:16:30.450683

// update: 2026-05-14 23:16:42.932724

// update: 2026-05-14 23:16:45.155011

// update: 2026-05-14 23:16:45.919877

// update: 2026-05-14 23:16:46.785862

// update: 2026-05-14 23:18:07.296332

// update: 2026-05-14 23:18:13.046109

// update: 2026-05-14 23:18:16.743633

// update: 2026-05-14 23:18:18.826529

// update: 2026-05-14 23:18:24.218155

// update: 2026-05-14 23:18:24.803864

// update: 2026-05-14 23:18:26.153669

// update: 2026-05-14 23:18:28.493867

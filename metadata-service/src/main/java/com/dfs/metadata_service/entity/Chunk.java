// Chunk.java
package com.dfs.metadata_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Chunk {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "file_id", nullable = false)
    private File file;

    private Integer chunkIndex;

    private String storageNodeIds;

    private String checksum;

    public Long getStorageNodeId() {
        return null;
    }
}
// update: 2026-05-14 22:53:30.420442

// update: 2026-05-14 23:03:28.347741

// update: 2026-05-14 23:03:31.651678

// update: 2026-05-14 23:03:39.514177

// update: 2026-05-14 23:16:19.322199

// update: 2026-05-14 23:16:20.697630

// update: 2026-05-14 23:16:21.287157

// update: 2026-05-14 23:16:30.743917

// update: 2026-05-14 23:16:32.773834

// update: 2026-05-14 23:16:34.238841

// update: 2026-05-14 23:16:34.617925

// update: 2026-05-14 23:16:38.766606

// update: 2026-05-14 23:16:40.513594

// update: 2026-05-14 23:18:14.291883

// update: 2026-05-14 23:18:15.258609

// update: 2026-05-14 23:18:21.015650

// ChunkRepository.java
package com.dfs.metadata_service.repository;

import com.dfs.metadata_service.entity.Chunk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChunkRepository extends JpaRepository<Chunk, Long> {
    List<Chunk> findByFileId(Long fileId);
    void deleteByFileId(Long fileId);

}
// update: 2026-05-14 23:03:27.757651

// update: 2026-05-14 23:03:27.951597

// update: 2026-05-14 23:03:29.789850

// update: 2026-05-14 23:03:33.600386

// update: 2026-05-14 23:03:45.061800

// update: 2026-05-14 23:03:45.449794

// update: 2026-05-14 23:16:23.622820

// update: 2026-05-14 23:16:24.994709

// update: 2026-05-14 23:16:26.840582

// update: 2026-05-14 23:16:28.608656

// update: 2026-05-14 23:16:29.484051

// update: 2026-05-14 23:16:35.763801

// update: 2026-05-14 23:16:37.523029

// update: 2026-05-14 23:16:39.927974

// update: 2026-05-14 23:16:43.804625

// update: 2026-05-14 23:18:08.311046

// update: 2026-05-14 23:18:31.045139

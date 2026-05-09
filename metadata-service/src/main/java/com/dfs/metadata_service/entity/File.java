// File.java
package com.dfs.metadata_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class File {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String filename;

    private Long totalSize;

    private Integer totalChunks;

    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "file", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Chunk> chunks;
}
// update: 2026-05-14 23:03:28.734376

// update: 2026-05-14 23:03:37.244133

// update: 2026-05-14 23:03:44.084139

// update: 2026-05-14 23:03:47.514970

// update: 2026-05-14 23:16:33.260407

// update: 2026-05-14 23:16:34.047620

// update: 2026-05-14 23:16:34.426761

// update: 2026-05-14 23:16:45.346331

// update: 2026-05-14 23:18:06.908156

// update: 2026-05-14 23:18:10.084429

// update: 2026-05-14 23:18:21.500487

// update: 2026-05-14 23:18:24.021212

// update: 2026-05-14 23:18:28.302429

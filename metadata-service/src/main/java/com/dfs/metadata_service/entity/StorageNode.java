// StorageNode.java
package com.dfs.metadata_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StorageNode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ipAddress;

    private Integer port;

    @Enumerated(EnumType.STRING)
    private Status status;

    private LocalDateTime lastHeartbeat;

    private Long availableSpace;

    public enum Status {
        ACTIVE,
        INACTIVE,
        DOWN
    }
}
// update: 2026-05-14 23:03:24.082535

// update: 2026-05-14 23:03:27.165083

// update: 2026-05-14 23:16:17.113511

// update: 2026-05-14 23:16:33.850521

// update: 2026-05-14 23:16:34.806610

// update: 2026-05-14 23:16:38.576438

// update: 2026-05-14 23:16:42.543946

// update: 2026-05-14 23:16:44.762854

// update: 2026-05-14 23:16:44.959453

// update: 2026-05-14 23:18:20.235573

// update: 2026-05-14 23:18:22.095726

// update: 2026-05-14 23:18:25.377908

// update: 2026-05-14 23:18:26.539097

// update: 2026-05-14 23:18:27.524277

// update: 2026-05-14 23:18:29.857524

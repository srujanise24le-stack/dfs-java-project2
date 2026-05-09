// StorageNodeRepository.java
package com.dfs.metadata_service.repository;

import com.dfs.metadata_service.entity.StorageNode;
import com.dfs.metadata_service.entity.StorageNode.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface StorageNodeRepository extends JpaRepository<StorageNode, Long> {
    Optional<StorageNode> findByIpAddressAndPort(String ipAddress, Integer port);
    List<StorageNode> findByStatus(Status status);
}

// update: 2026-05-14 22:53:30.034017

// update: 2026-05-14 22:53:30.225283

// update: 2026-05-14 23:03:26.956454

// update: 2026-05-14 23:03:30.182593

// update: 2026-05-14 23:03:37.438615

// update: 2026-05-14 23:03:40.311503

// update: 2026-05-14 23:03:41.618914

// update: 2026-05-14 23:03:41.814123

// update: 2026-05-14 23:16:24.504854

// update: 2026-05-14 23:16:25.189187

// update: 2026-05-14 23:16:33.069258

// update: 2026-05-14 23:16:37.330920

// update: 2026-05-14 23:16:38.962132

// update: 2026-05-14 23:16:40.706161

// update: 2026-05-14 23:16:46.200526

// update: 2026-05-14 23:18:09.006981

// update: 2026-05-14 23:18:10.279562

// update: 2026-05-14 23:18:10.663612

// update: 2026-05-14 23:18:14.675993

// update: 2026-05-14 23:18:14.868074

// update: 2026-05-14 23:18:17.827367

// update: 2026-05-14 23:18:21.892243

// update: 2026-05-14 23:18:29.084180

package com.dfs.storage.controller;

import com.dfs.storage.service.HeartbeatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/heartbeat")
@RequiredArgsConstructor
public class HeartbeatController {

    private final HeartbeatService service;

    @PostMapping("/stop")
    public String stop() {
        service.setHeartbeatEnabled(false);
        return "Heartbeat stopped";
    }

    @PostMapping("/start")
    public String start() {
        service.setHeartbeatEnabled(true);
        return "Heartbeat started";
    }
}
// update: 2026-05-14 23:03:29.406534

// update: 2026-05-14 23:03:29.986788

// update: 2026-05-14 23:03:30.571983

// update: 2026-05-14 23:03:38.236547

// update: 2026-05-14 23:03:38.629149

// update: 2026-05-14 23:16:18.929091

// update: 2026-05-14 23:16:23.424549

// update: 2026-05-14 23:16:27.834040

// update: 2026-05-14 23:16:29.675726

// update: 2026-05-14 23:16:29.875493

// update: 2026-05-14 23:16:36.156517

// update: 2026-05-14 23:16:43.131679

// update: 2026-05-14 23:18:07.499355

// update: 2026-05-14 23:18:09.389016

// update: 2026-05-14 23:18:09.884557

// update: 2026-05-14 23:18:19.026799

// update: 2026-05-14 23:18:25.190801

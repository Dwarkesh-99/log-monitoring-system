package com.mylogapp.logmonitor.controller;

import com.mylogapp.logmonitor.model.LogResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.InetAddress;    
import java.time.LocalDateTime;

@RestController
public class LogController {

    private static final Logger logger = LoggerFactory.getLogger(LogController.class);
    private static final String SERVICE_NAME = "log-monitor-service";

    private String getHostName() {
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (Exception e) {
            return "unknown-host";
        }
    }

    @GetMapping("/log/info")
    public LogResponse infoLog() {

        LogResponse response = new LogResponse(
                LocalDateTime.now(),
                SERVICE_NAME,
                "INFO",
                "Health check successful",
                getHostName(),
                "UP",
                "Running"
        );

        logger.info("ServiceStatus={} Host={} Message={}",
                response.getStatus(), response.getHost(), response.getMessage());

        return response;
    }

    @GetMapping("/log/error")
    public LogResponse errorLog() {

        LogResponse response = new LogResponse(
                LocalDateTime.now(),
                SERVICE_NAME,
                "ERROR",
                "Database connection timeout (simulated)",
                getHostName(),
                "DOWN",
                "Crashed"
        );

        logger.error("ServiceStatus={} Host={} Message={}",
                response.getStatus(), response.getHost(), response.getMessage());

        return response;
    }
}

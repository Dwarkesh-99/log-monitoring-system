package com.mylogapp.logmonitor.model;

import java.time.LocalDateTime;

public class LogResponse {

    private LocalDateTime timestamp;
    private String service;
    private String level;
    private String message;
    private String host;
    private String status;
    private String instance;

    public LogResponse(LocalDateTime timestamp, String service, String level,
                       String message, String host, String status, String instance) {
        this.timestamp = timestamp;
        this.service = service;
        this.level = level;
        this.message = message;
        this.host = host;
        this.status = status;
        this.instance = instance;
    }

    public LocalDateTime getTimestamp() { return timestamp; }
    public String getService() { return service; }
    public String getLevel() { return level; }
    public String getMessage() { return message; }
    public String getHost() { return host; }
    public String getStatus() { return status; }
    public String getInstance() { return instance; }
}


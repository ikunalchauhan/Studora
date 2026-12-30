package com.example.studentManagement.StudentManagement.dto;

import java.time.Instant;

public class ErrorResponse {
    private String message;
    private Integer statusCode;
    private Instant timestamp;
    private String path;

    public ErrorResponse(String message, Integer statusCode, Instant timestamp, String path) {
        this.message = message;
        this.statusCode = statusCode;
        this.timestamp = timestamp;
        this.path = path;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    @Override
    public String toString() {
        return "ErrorResponse{" +
                "message='" + message + '\'' +
                ", statusCode=" + statusCode +
                ", timestamp=" + timestamp +
                ", path='" + path + '\'' +
                '}';
    }
}

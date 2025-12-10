package org.example.library;

import java.security.Timestamp;
import java.time.Instant;
import java.util.List;

public class ApiError {
    private Instant  timestamp = Instant.now();
    private int status;
    private String error;
    private String message;
    private String path;
    private List<FieldErrorItem> errors;

    public ApiError timeStamp(Instant timestamp) {
        this.timestamp = timestamp;
        return this;
    }
    public ApiError status(int status) {
        this.status = status;
        return this;
    }
    public ApiError path(String path) {
        this.path = path;
        return this;
    }
    public ApiError error(String error) {
        this.error = error;
        return this;
    }
    public ApiError message(String message) {
        this.message = message;
        return this;
    }
    public ApiError errors(List<FieldErrorItem> errors) {
        this.errors = errors;
        return this;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public List<FieldErrorItem> getErrors() {
        return errors;
    }

    public String getPath() {
        return path;
    }

    public String getError() {
        return error;
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public static class FieldErrorItem {
        private String field;
        private String message;
        public FieldErrorItem(String field, String message) {}

        public String getField() {
            return field;
        }

        public String getMessage() {
            return message;
        }
    }

}


package com.razorassign.core.error;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.http.HttpStatus;

public class ApiProblem {
    private Instant timestamp;
    private String path;
    private int status;
    private String error;
    private String message;
    private List<String> details;

    public ApiProblem() {
    }

    private ApiProblem(Instant timestamp, String path, int status, String error, String message, List<String> details) {
        this.timestamp = timestamp;
        this.path = path;
        this.status = status;
        this.error = error;
        this.message = message;
        this.details = details;
    }

    public static ApiProblem of(HttpStatus status, String path, String message, List<String> details) {
        List<String> safeDetails = details == null ? Collections.emptyList() : new ArrayList<>(details);
        return new ApiProblem(
                Instant.now(),
                path,
                status.value(),
                status.getReasonPhrase(),
                message,
                safeDetails
        );
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getPath() {
        return path;
    }

    public int getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }

    public String getMessage() {
        return message;
    }

    public List<String> getDetails() {
        return details;
    }
}

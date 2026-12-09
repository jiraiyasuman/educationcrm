package com.admin_service.handler;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class GenericResponse {

    private HttpStatus responseStatus;
    private String status;
    private String message;
    private Object data;

    public GenericResponse() {
    }

    public GenericResponse(HttpStatus responseStatus,
                           String status,
                           String message,
                           Object data) {

        this.responseStatus = responseStatus;
        this.status = status;
        this.message = message;
        this.data = data;
    }

    // Getters and Setters

    public HttpStatus getResponseStatus() {
        return responseStatus;
    }

    public void setResponseStatus(HttpStatus responseStatus) {
        this.responseStatus = responseStatus;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    // Static Builder Method

    public static GenericResponseBuilder builder() {
        return new GenericResponseBuilder();
    }

    // Builder Design Pattern

    public static class GenericResponseBuilder {

        private HttpStatus responseStatus;
        private String status;
        private String message;
        private Object data;

        public GenericResponseBuilder responseStatus(
                HttpStatus responseStatus) {

            this.responseStatus = responseStatus;
            return this;
        }

        public GenericResponseBuilder status(String status) {

            this.status = status;
            return this;
        }

        public GenericResponseBuilder message(String message) {

            this.message = message;
            return this;
        }

        public GenericResponseBuilder data(Object data) {

            this.data = data;
            return this;
        }

        public GenericResponse build() {

            return new GenericResponse(
                    responseStatus,
                    status,
                    message,
                    data
            );
        }
    }

    // Create HTTP Response

    public ResponseEntity<?> create() {

        Map<String, Object> map = new LinkedHashMap<>();

        map.put("status", status);
        map.put("message", message);

        if (data != null) {
            map.put("data", data);
        }

        return ResponseEntity
                .status(responseStatus)
                .body(map);
    }
}
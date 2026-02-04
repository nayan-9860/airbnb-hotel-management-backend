package com .coding.airBnbApp.advice;


import java.time.LocalDateTime;

public class ApiResponse<T> {

    private T data;
    private ApiError error;
    private LocalDateTime timeStamp;

    public ApiResponse() {
        this.timeStamp = LocalDateTime.now();
    }

    public ApiResponse(T data, ApiError error) {
        this.data = data;
        this.error = error;
        this.timeStamp = LocalDateTime.now();
    }

    public T getData() {
        return data;
    }

    public ApiError getError() {
        return error;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }
}

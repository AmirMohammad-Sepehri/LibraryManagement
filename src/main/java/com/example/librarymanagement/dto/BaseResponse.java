package com.example.librarymanagement.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"message", "status", "timestamp", "data"})
public class BaseResponse<T> {
    private int status;
    private String message;
    private LocalDateTime timestamp;
    private T data;

    public static <T> BaseResponse<T> success(T data, String message) {
        return BaseResponse.<T>builder()
                .status(200)
                .message(message)
                .timestamp(LocalDateTime.now())
                .data(data)
                .build();
    }
    public static BaseResponse success( String message) {
        return BaseResponse.builder()
                .status(200)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();
    }
    public static <T> BaseResponse<T> error(int status, String message) {
        return BaseResponse.<T>builder()
                .status(status)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();
    }
}

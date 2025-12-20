package com.steven.backend.user_management.common;

public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;
    private Object errors;

    private ApiResponse(boolean success, String message, T data, Object errors){
        this.success = success;
        this.message = message;
        this.data = data;
        this.errors = errors;
    }

    // Factory methods

    public static <T> ApiResponse<T> success(String message, T data){
        return new ApiResponse<>(true, message, data, null);
    }

    public static <T> ApiResponse<T> error(String message, Object errors){
        return new ApiResponse<>(false, message, null, errors);
    }
// getter
    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public T getData() {
        return data;
    }

    public Object getErrors() {
        return errors;
    }
}

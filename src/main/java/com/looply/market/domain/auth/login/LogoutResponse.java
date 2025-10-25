package com.looply.market.domain.auth.login;

public class LogoutResponse<T> {
    private boolean success;
    private String message;
    private T data;
    private int statusCode;

    // 생성자
    public LogoutResponse() {}

    public LogoutResponse(boolean success, String message, T data, int statusCode) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.statusCode = statusCode;
    }

    // 성공 응답을 위한 static 메소드
    public static <T> LogoutResponse<T> ok(T data) {
        return new LogoutResponse<>(true, "로그아웃 성공", data, 200);
    }

    public static <T> LogoutResponse<T> ok(T data, String message) {
        return new LogoutResponse<>(true, message, data, 200);
    }

    // 실패 응답을 위한 static 메소드
    public static <T> LogoutResponse<T> error(String message) {
        return new LogoutResponse<>(false, message, null, 400);
    }

    public static <T> LogoutResponse<T> error(String message, int statusCode) {
        return new LogoutResponse<>(false, message, null, statusCode);
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }
}
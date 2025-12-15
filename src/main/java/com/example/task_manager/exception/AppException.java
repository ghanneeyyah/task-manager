package com.example.task_manager.exception;

public abstract class AppException extends RuntimeException {
    private final int statusCode;

    public AppException(String message, int statusCode){
        super(message);
        this.statusCode = statusCode;
    }

    public int getStatusCode(){
        return statusCode;
    }
}

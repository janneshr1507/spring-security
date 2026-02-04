package com.eidiko.exception;

public class BusinessException extends RuntimeException{
    BusinessException(String message) {
        super(message);
    }
}

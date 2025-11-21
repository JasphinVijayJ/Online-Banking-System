package com.obs.exception;

public class EmptyUserRecordsException extends RuntimeException {

    public EmptyUserRecordsException(String message) {
        super(message);
    }
}
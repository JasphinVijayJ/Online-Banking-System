package com.obs.exception;

public class EmptyTransactionRecordsException extends RuntimeException {

    public EmptyTransactionRecordsException(String message) {
        super(message);
    }
}
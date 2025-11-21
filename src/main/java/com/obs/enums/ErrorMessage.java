package com.obs.enums;

public enum ErrorMessage {

    USER_NOT_FOUND("User account does not exist with Account number: "),
    INVALID_USER_AGE("User must be at least 18 years old"),
    EMPTY_USER_RECORDS("User records are empty in the system."),
    EMAIL_ALREADY_EXISTS("Email already exists. Please use a different email."),
    INVALID_DEPOSIT_AMOUNT("Deposit amount must be greater than one or equal to one."),
    INVALID_WITHDRAW_AMOUNT("Withdrawal amount must be greater than one or equal to one."),
    INSUFFICIENT_BALANCE("Insufficient balance in account."),
    SENDER_NOT_FOUND("Sender account does not exist."),
    RECEIVER_NOT_FOUND("Receiver account does not exist."),
    INVALID_TRANSFER("Invalid transfer request: sender and receiver cannot be the same"),
    INVALID_TRANSFER_AMOUNT("Transfer amount must be greater than one or equal to one."),
    EMPTY_TRANSACTION_RECORDS("Transaction records are empty in the system.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
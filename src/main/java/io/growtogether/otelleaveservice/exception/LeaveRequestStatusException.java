package io.growtogether.otelleaveservice.exception;

public class LeaveRequestStatusException extends RuntimeException {
    public LeaveRequestStatusException(String message) {
        super(message);
    }
}

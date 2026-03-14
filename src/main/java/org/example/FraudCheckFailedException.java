package org.example;

public class FraudCheckFailedException extends AppException {
    public FraudCheckFailedException(String message) {
        super(message, null);
    }
}

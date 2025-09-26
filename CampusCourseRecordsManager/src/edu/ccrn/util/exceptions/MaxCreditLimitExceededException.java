package edu.ccrm.util.exceptions;

public class MaxCreditLimitExceededException extends RuntimeException {
    public MaxCreditLimitExceededException(String message) {
        super(message);
    }
    
    public MaxCreditLimitExceededException(int current, int max) {
        super(String.format("Credit limit exceeded: %d/%d credits", current, max));
    }
}
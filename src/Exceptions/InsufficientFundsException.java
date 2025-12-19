package Exceptions;

public class InsufficientFundsException extends RuntimeException {
    
    public InsufficientFundsException(int requested, int available) {
        super(String.format("Insufficient funds: requested %d, available %d", requested, available));
    }
    
    public InsufficientFundsException(String message) {
        super(message);
    }
}

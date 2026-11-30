package Additions;

public class InvalidAmountException extends RuntimeException {
    private String message;
    public InvalidAmountException(String message) {
        this.message = message;
    }
}

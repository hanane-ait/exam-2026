package ma.enset.transfer.exception;

public class InvalidTransferStatusException extends RuntimeException {

    public InvalidTransferStatusException(String message) {
        super(message);
    }
}
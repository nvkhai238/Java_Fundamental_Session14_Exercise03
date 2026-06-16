package exception;

// Lỗi khi rút quá số dư hiện có
public class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}
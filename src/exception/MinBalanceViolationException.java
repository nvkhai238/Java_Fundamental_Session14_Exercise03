package exception;

// Lỗi khi vi phạm số dư tối thiểu
public class MinBalanceViolationException extends Exception {
    public MinBalanceViolationException(String message) {
        super(message);
    }
}
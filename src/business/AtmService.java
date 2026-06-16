package business;

import exception.InsufficientBalanceException;
import exception.MinBalanceViolationException;
import model.Account;

public class AtmService {
    private final Account account;

    // Khởi tạo ATM với tài khoản có sẵn 1.000.000đ
    public AtmService() {
        this.account = new Account(1000000);
    }

    public Account getAccount() {
        return this.account;
    }

    public void executeWithdraw(double amount) throws InsufficientBalanceException, MinBalanceViolationException {
        // Điều kiện 1: Số tiền rút phải lớn hơn 0
        if (amount <= 0) {
            throw new IllegalArgumentException("Lỗi: Số tiền rút phải lớn hơn 0!");
        }

        // Điều kiện 2: Số tiền rút lớn hơn số dư hiện có
        if (amount > account.getBalance()) {
            throw new InsufficientBalanceException("Lỗi: Số tiền rút vượt quá số dư!");
        }

        // Điều kiện 3: Số dư còn lại sau khi rút nhỏ hơn số dư tối thiểu (50.000đ)
        if (account.getBalance() - amount < account.getMinBalance()) {
            throw new MinBalanceViolationException("Lỗi: Tài khoản phải duy trì số dư tối thiểu 50.000 đồng!");
        }

        // Nếu vượt qua tất cả các điều kiện trên -> Tiến hành trừ tiền
        account.withdraw(amount);
    }
}
package model;

public class Account {
    private double balance;
    private final double MIN_BALANCE = 50000;

    public Account(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public double getMinBalance() {
        return MIN_BALANCE;
    }

    // Phương thức trừ tiền khi giao dịch thành công
    public void withdraw(double amount) {
        this.balance -= amount;
    }
}
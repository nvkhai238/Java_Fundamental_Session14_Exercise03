package presentation;

import business.AtmService;
import exception.InsufficientBalanceException;
import exception.MinBalanceViolationException;

import java.text.DecimalFormat;
import java.util.Scanner;

public class AtmClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AtmService atmService = new AtmService();
        // Định dạng hiển thị tiền tệ (V dụ: 1,000,000đ)
        DecimalFormat formatter = new DecimalFormat("#,### VNĐ");

        System.out.println("====== MÔ PHỎNG HỆ THỐNG ATM ======");

        while (true) {
            System.out.println("\nSố dư hiện tại của bạn: " + formatter.format(atmService.getAccount().getBalance()));
            System.out.print("Nhập số tiền muốn rút (hoặc gõ 'exit' để thoát): ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Cảm ơn bạn đã sử dụng dịch vụ ATM!");
                break;
            }

            try {
                // 1. Xử lý ngoại lệ nhập không phải là số
                double amount = Double.parseDouble(input);

                // 2. Gọi tầng Business để kiểm tra nghiệp vụ và thực hiện rút tiền
                atmService.executeWithdraw(amount);

                // 3. Thông báo nếu thành công
                System.out.println("--- GIAO DỊCH THÀNH CÔNG ---");
                System.out.println("Số tiền đã rút: " + formatter.format(amount));
                System.out.println("Số dư còn lại: " + formatter.format(atmService.getAccount().getBalance()));

            } catch (NumberFormatException e) {
                // Bắt lỗi khi người dùng nhập chữ hoặc ký tự đặc biệt
                System.out.println("Lỗi: Vui lòng nhập một số hợp lệ!");
            } catch (InsufficientBalanceException | MinBalanceViolationException | IllegalArgumentException e) {
                // Bắt các lỗi nghiệp vụ được ném ra từ tầng Business
                System.out.println(e.getMessage());
            }
        }

        scanner.close();
    }
}
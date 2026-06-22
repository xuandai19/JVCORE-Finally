package presentation;

import business.IAuthService;
import business.impl.AuthServiceImpl;
import model.Customer;
import utils.InputValidator;

public class AuthView {
    private IAuthService authService = new AuthServiceImpl();
    private MainView mainView = new MainView();

    public Customer showLoginMenu() {
        do {
            System.out.println("========== HỆ THỐNG QUẢN LÝ CỬA HÀNG ĐIỆN THOẠI ==========");
            System.out.println("1. Đăng nhập");
            System.out.println("2. Đăng ký");
            System.out.println("3. Thoát");

            int choice = InputValidator.getInt("Lựa chọn: ");
            switch (choice) {
                case 1:
                    Customer customer = login();
                    if (customer != null) return customer;
                    break;
                case 2:
                    register();
                    break;
                case 3:
                    System.out.println("Cảm ơn bạn đã sử dụng hệ thống!");
                    System.exit(0);
                default:
                    System.err.println("Lựa chọn không hợp lệ!");
            }
        } while (true);
    }

    private Customer login() {
        System.out.println("========== ĐĂNG NHẬP HỆ THỐNG ==========");
        String email = InputValidator.getNonEmptyString("Email: ");
        String password = InputValidator.getNonEmptyString("Mật khẩu: ");
        Customer customer = authService.login(email, password);
        if (customer == null) {
            System.err.println("Sai email hoặc mật khẩu!");
            return null;
        }
        if (!"ADMIN".equals(customer.getRole())) {
            System.err.println("Chỉ Admin mới được phép sử dụng hệ thống quản lý!");
            return null;
        }
        System.out.println("Đăng nhập thành công! Chào " + customer.getName());
        return customer;
    }

    private void register() {
        System.out.println("========== ĐĂNG KÝ TÀI KHOẢN KHÁCH HÀNG ==========");
        Customer customer = new Customer();
        customer.setName(InputValidator.getNonEmptyString("Họ tên: "));
        customer.setPhone(InputValidator.getNonEmptyString("Số điện thoại: "));
        customer.setEmail(InputValidator.getNonEmptyString("Email: "));
        customer.setPassword(InputValidator.getNonEmptyString("Mật khẩu: "));
        customer.setAddress(InputValidator.getNonEmptyString("Địa chỉ: "));
        if (authService.register(customer)) {
            System.out.println("Đăng ký thành công! Bạn có thể đăng nhập bằng tài khoản vừa tạo.");
        } else {
            System.err.println("Đăng ký thất bại. Có thể email đã tồn tại.");
        }
    }
}
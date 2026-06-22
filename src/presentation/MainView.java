package presentation;

import model.Customer;
import utils.InputValidator;

public class MainView {
    private ProductView productView = new ProductView();
    private CustomerView customerView = new CustomerView();
    private InvoiceView invoiceView = new InvoiceView();

    public void showMainMenu(Customer admin) {
        do {
            System.out.println("========== HỆ THỐNG QUẢN LÝ CỬA HÀNG ĐIỆN THOẠI ==========");
            System.out.println("Xin chào: " + admin.getName() + " (Admin)");
            System.out.println("1. Quản lý Điện thoại");
            System.out.println("2. Quản lý Khách hàng");
            System.out.println("3. Quản lý Hóa đơn & Thống kê");
            System.out.println("4. Đăng xuất");
            System.out.println("0. Thoát chương trình");

            int choice = InputValidator.getInt("Lựa chọn: ");
            switch (choice) {
                case 1:
                    productView.showMenu();
                    break;
                case 2:
                    customerView.showMenu();
                    break;
                case 3:
                    invoiceView.showMenu();
                    break;
                case 4:
                    System.out.println("Đăng xuất thành công!");
                    return;
                case 0:
                    System.out.println("Cảm ơn bạn đã sử dụng hệ thống!");
                    System.exit(0);
                default:
                    System.err.println("Lựa chọn không hợp lệ!");
            }
        } while (true);
    }
}
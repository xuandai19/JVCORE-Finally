package presentation;

import business.ICustomerService;
import business.impl.CustomerServiceImpl;
import model.Customer;
import utils.InputValidator;

import java.util.List;

public class CustomerView {
    private ICustomerService customerService = new CustomerServiceImpl();

    public void showMenu() {
        do {
            System.out.println("========== QUẢN LÝ KHÁCH HÀNG ==========");
            System.out.println("1. Xem danh sách khách hàng");
            System.out.println("2. Thêm mới khách hàng");
            System.out.println("3. Cập nhật thông tin khách hàng");
            System.out.println("4. Xóa khách hàng");
            System.out.println("0. Quay lại menu chính");

            int choice = InputValidator.getInt("Lựa chọn: ");
            switch (choice) {
                case 1:
                    displayAllCustomer();
                    break;
                case 2:
                    addCustomer();
                    break;
                case 3:
                    updateCustomer();
                    break;
                case 4:
                    deleteCustomer();
                    break;
                case 0:
                    return;
                default:
                    System.err.println("Lựa chọn không hợp lệ!");
            }
            System.out.println("Nhấn Enter để tiếp tục...");
            try { System.in.read(); } catch (Exception e) {}
        } while (true);
    }

    private void displayAllCustomer() {
        List<Customer> customer = customerService.findAll();
        if (customer.isEmpty()) {
            System.out.println("Chưa có khách hàng nào.");
            return;
        }
        System.out.printf("%-5s %-25s %-15s %-25s %-20s\n", "ID", "Tên", "SĐT", "Email", "Địa chỉ");
        for (Customer u : customer) {
            if ("CUSTOMER".equals(u.getRole())) {
                System.out.printf("%-5d %-25s %-15s %-25s %-20s\n",
                        u.getId(), u.getName(), u.getPhone(), u.getEmail(), u.getAddress());
            }
        }
    }

    private void addCustomer() {
        System.out.println("========== THÊM KHÁCH HÀNG ==========");
        Customer c = new Customer();
        c.setName(InputValidator.getNonEmptyString("Họ tên: "));
        c.setPhone(InputValidator.getNonEmptyString("Số điện thoại: "));
        c.setEmail(InputValidator.getNonEmptyString("Email: "));
        c.setPassword(InputValidator.getNonEmptyString("Mật khẩu: "));
        c.setAddress(InputValidator.getNonEmptyString("Địa chỉ: "));
        if (customerService.addCustomer(c)) {
            System.out.println("Thêm khách hàng thành công!");
        } else {
            System.err.println("Thêm thất bại (có thể email đã tồn tại).");
        }
    }

    private void updateCustomer() {
        int id = InputValidator.getInt("Nhập ID khách hàng cần cập nhật: ");
        Customer c = customerService.findById(id);
        if (c == null || !"CUSTOMER".equals(c.getRole())) {
            System.err.println("Không tìm thấy khách hàng với ID: " + id);
            return;
        }
        String name = InputValidator.getNonEmptyString("Tên mới " + c.getName());
        if (!name.isEmpty()) c.setName(name);
        String phone = InputValidator.getNonEmptyString("SĐT mới " + c.getPhone());
        if (!phone.isEmpty()) c.setPhone(phone);
        String email = InputValidator.getNonEmptyString("Email mới " + c.getEmail());
        if (!email.isEmpty()) c.setEmail(email);
        String address = InputValidator.getNonEmptyString("Địa chỉ mới " + c.getAddress());
        if (!address.isEmpty()) c.setAddress(address);
        if (customerService.updateCustomer(c)) {
            System.out.println("Cập nhật thành công!");
        } else {
            System.err.println("Cập nhật thất bại.");
        }
    }

    private void deleteCustomer() {
        int id = InputValidator.getInt("Nhập ID khách hàng cần xóa: ");
        Customer c = customerService.findById(id);
        if (c == null || !"CUSTOMER".equals(c.getRole())) {
            System.err.println("Không tìm thấy khách hàng với ID: " + id);
            return;
        }
        if (InputValidator.getYesNo("Bạn có chắc chắn muốn xóa khách hàng " + c.getName() + "?")) {
            if (customerService.deleteCustomer(id)) {
                System.out.println("Xóa thành công!");
            } else {
                System.err.println("Xóa thất bại.");
            }
        } else {
            System.out.println("Hủy xóa.");
        }
    }
}
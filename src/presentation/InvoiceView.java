package presentation;

import business.IInvoiceService;
import business.IProductService;
import business.ICustomerService;
import business.impl.InvoiceServiceImpl;
import business.impl.ProductServiceImpl;
import business.impl.CustomerServiceImpl;
import model.Customer;
import model.Invoice;
import model.InvoiceDetail;
import model.Product;
import utils.InputValidator;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class InvoiceView {
    private IInvoiceService invoiceService = new InvoiceServiceImpl();
    private ICustomerService customerService = new CustomerServiceImpl();
    private IProductService productService = new ProductServiceImpl();

    public void showMenu() {
        do {
            System.out.println("========== QUẢN LÝ HÓA ĐƠN & THỐNG KÊ ==========");
            System.out.println("1. Tạo hóa đơn bán hàng");
            System.out.println("2. Xem danh sách hóa đơn");
            System.out.println("3. Tìm kiếm hóa đơn");
            System.out.println("4. Thống kê doanh thu");
            System.out.println("0. Quay lại menu chính");

            int choice = InputValidator.getInt("Lựa chọn: ");
            switch (choice) {
                case 1:
                    createInvoice();
                    break;
                case 2:
                    displayAllInvoices();
                    break;
                case 3:
                    searchInvoiceMenu();
                    break;
                case 4:
                    statisticMenu();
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

    private void createInvoice() {
        System.out.println("========== TẠO HÓA ĐƠN MỚI ==========");
        int customerId = InputValidator.getInt("Nhập ID khách hàng: ");
        Customer customer = customerService.findById(customerId);
        if (customer == null || !"CUSTOMER".equals(customer.getRole())) {
            System.err.println("Khách hàng không tồn tại!");
            return;
        }
        System.out.println("Khách hàng: " + customer.getName());

        List<InvoiceDetail> details = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;
        do {
            System.out.println("\n--- Thêm sản phẩm vào hóa đơn ---");
            int productId = InputValidator.getInt("Mã sản phẩm (nhập 0 để kết thúc): ");
            if (productId == 0) break;
            Product p = productService.findById(productId);
            if (p == null) {
                System.err.println("Sản phẩm không tồn tại!");
                continue;
            }
            System.out.println("Sản phẩm: " + p.getName() + " | Giá: " + p.getPrice() + " | Tồn kho: " + p.getStock());
            int qty = InputValidator.getInt("Số lượng: ");
            if (qty > p.getStock()) {
                System.err.println("Số lượng vượt quá tồn kho!");
                continue;
            }
            InvoiceDetail detail = new InvoiceDetail();
            detail.setProductId(productId);
            detail.setQuantity(qty);
            detail.setUnitPrice(p.getPrice());
            details.add(detail);
            total = total.add(p.getPrice().multiply(BigDecimal.valueOf(qty)));
            System.out.println("Đã thêm. Tạm tính: " + total);
        } while (true);
        if (details.isEmpty()) {
            System.err.println("Chưa có sản phẩm nào, hủy tạo hóa đơn.");
            return;
        }
        System.out.println("Tổng tiền hóa đơn: " + total);
        if (InputValidator.getYesNo("Xác nhận tạo hóa đơn?")) {
            if (invoiceService.createInvoice(customerId, details)) {
                System.out.println("Tạo hóa đơn thành công!");
            } else {
                System.err.println("Tạo hóa đơn thất bại.");
            }
        } else {
            System.out.println("Hủy tạo hóa đơn.");
        }
    }

    private void displayAllInvoices() {
        List<Invoice> invoices = invoiceService.getAllInvoices();
        if (invoices.isEmpty()) {
            System.out.println("Chưa có hóa đơn nào.");
            return;
        }
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        System.out.printf("%-5s %-10s %-20s %-15s\n", "ID", "Khách hàng", "Ngày tạo", "Tổng tiền");
        for (Invoice inv : invoices) {
            Customer customer = customerService.findById(inv.getCustomerId());
            String customerName = (customer != null) ? customer.getName() : "N/A";
            System.out.printf("%-5d %-10s %-20s %-15.2f\n",
                    inv.getId(),
                    customerName,
                    sdf.format(inv.getCreatedAt()),
                    inv.getTotalAmount());
        }
    }

    private void searchInvoiceMenu() {
        do {
            System.out.println("========== TÌM KIẾM HÓA ĐƠN ==========");
            System.out.println("1. Theo tên khách hàng");
            System.out.println("2. Theo ngày tạo");
            System.out.println("0. Quay lại");
            int choice = InputValidator.getInt("Lựa chọn: ");
            List<Invoice> results = null;
            switch (choice) {
                case 1:
                    String name = InputValidator.getNonEmptyString("Nhập tên khách hàng: ");
                    results = invoiceService.searchByCustomerName(name);
                    break;
                case 2:
                    String dateStr = InputValidator.getNonEmptyString("Nhập ngày (dd/MM/yyyy): ");
                    try {
                        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                        Date date = sdf.parse(dateStr);
                        results = invoiceService.searchByDate(date);
                    } catch (Exception e) {
                        System.err.println("Sai định dạng ngày!");
                    }
                    break;
                case 0:
                    return;
                default:
                    System.err.println("Lựa chọn không hợp lệ!");
            }
            if (results != null) {
                if (results.isEmpty()) {
                    System.out.println("Không tìm thấy hóa đơn nào.");
                } else {
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
                    for (Invoice inv : results) {
                        Customer customer = customerService.findById(inv.getCustomerId());
                        System.out.printf("Hóa đơn #%d - Khách: %s - Ngày: %s - Tổng: %.2f\n",
                                inv.getId(),
                                customer != null ? customer.getName() : "N/A",
                                sdf.format(inv.getCreatedAt()),
                                inv.getTotalAmount());
                    }
                }
            }
            System.out.println("Nhấn Enter để tiếp tục...");
            try { System.in.read(); } catch (Exception e) {}
        } while (true);
    }

    private void statisticMenu() {
        do {
            System.out.println("========== THỐNG KÊ DOANH THU ==========");
            System.out.println("1. Theo ngày");
            System.out.println("2. Theo tháng");
            System.out.println("3. Theo năm");
            System.out.println("0. Quay lại");
            int choice = InputValidator.getInt("Lựa chọn: ");
            BigDecimal revenue = null;
            switch (choice) {
                case 1:
                    String dateStr = InputValidator.getNonEmptyString("Nhập ngày (dd/MM/yyyy): ");
                    try {
                        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                        Date date = sdf.parse(dateStr);
                        revenue = invoiceService.getRevenueByDate(date);
                        System.out.println("Doanh thu ngày " + dateStr + ": " + revenue + " VNĐ");
                    } catch (Exception e) {
                        System.err.println("Sai định dạng ngày!");
                    }
                    break;
                case 2:
                    int month = InputValidator.getInt("Nhập tháng (1-12): ");
                    int year = InputValidator.getInt("Nhập năm: ");
                    revenue = invoiceService.getRevenueByMonth(month, year);
                    System.out.println("Doanh thu tháng " + month + "/" + year + ": " + revenue + " VNĐ");
                    break;
                case 3:
                    int y = InputValidator.getInt("Nhập năm: ");
                    revenue = invoiceService.getRevenueByYear(y);
                    System.out.println("Doanh thu năm " + y + ": " + revenue + " VNĐ");
                    break;
                case 0:
                    return;
                default:
                    System.err.println("Lựa chọn không hợp lệ!");
            }
            if (revenue != null) {
                System.out.println("Nhấn Enter để tiếp tục...");
                try { System.in.read(); } catch (Exception e) {}
            }
        } while (true);
    }
}
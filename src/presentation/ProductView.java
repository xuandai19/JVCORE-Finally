package presentation;

import business.IProductService;
import business.impl.ProductServiceImpl;
import model.Product;
import utils.InputValidator;

import java.math.BigDecimal;
import java.util.List;

public class ProductView {
    private IProductService productService = new ProductServiceImpl();

    public void showMenu() {
        do {
            System.out.println("========== QUẢN LÝ ĐIỆN THOẠI ==========");
            System.out.println("1. Xem danh sách");
            System.out.println("2. Thêm mới sản phẩm");
            System.out.println("3. Cập nhật sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Tìm kiếm sản phẩm");
            System.out.println("0. Quay lại menu chính");

            int choice = InputValidator.getInt("Lựa chọn: ");
            switch (choice) {
                case 1:
                    displayAllProducts();
                    break;
                case 2:
                    addProduct();
                    break;
                case 3:
                    updateProduct();
                    break;
                case 4:
                    deleteProduct();
                    break;
                case 5:
                    searchMenu();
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

    private void displayAllProducts() {
        List<Product> products = productService.findAll();
        if (products.isEmpty()) {
            System.out.println("Chưa có sản phẩm nào.");
            return;
        }
        System.out.printf("%-5s %-30s %-15s %-15s %-10s\n", "ID", "Tên sản phẩm", "Hãng", "Giá", "Tồn kho");
        for (Product p : products) {
            System.out.printf("%-5d %-30s %-15s %-15.2f %-10d\n",
                    p.getId(), p.getName(), p.getBrand(), p.getPrice(), p.getStock());
        }
    }

    private void addProduct() {
        System.out.println("========== THÊM SẢN PHẨM ==========");
        Product p = new Product();
        p.setName(InputValidator.getNonEmptyString("Tên sản phẩm: "));
        p.setBrand(InputValidator.getNonEmptyString("Hãng: "));
        p.setPrice(BigDecimal.valueOf(InputValidator.getDouble("Giá bán: ")));
        p.setStock(InputValidator.getInt("Số lượng tồn kho: "));
        if (productService.addProduct(p)) {
            System.out.println("Thêm sản phẩm thành công! ID: " + p.getId());
        } else {
            System.err.println("Thêm thất bại.");
        }
    }

    private void updateProduct() {
        int id = InputValidator.getInt("Nhập ID sản phẩm cần cập nhật: ");
        Product p = productService.findById(id);
        if (p == null) {
            System.err.println("Không tìm thấy sản phẩm với ID: " + id);
            return;
        }
        String name = InputValidator.getNonEmptyString("Tên mới : ");
        if (!name.isEmpty()) p.setName(name);
        String brand = InputValidator.getNonEmptyString("Hãng mới ");
        if (!brand.isEmpty()) p.setBrand(brand);
        double price = InputValidator.getDouble("Giá mới ");
        if (price > 0) p.setPrice(BigDecimal.valueOf(price));
        int stock = InputValidator.getInt("Tồn kho mới ");
        if (stock >= 0) p.setStock(stock);
        if (productService.updateProduct(p)) {
            System.out.println("Cập nhật thành công!");
        } else {
            System.err.println("Cập nhật thất bại.");
        }
    }

    private void deleteProduct() {
        int id = InputValidator.getInt("Nhập ID sản phẩm cần xóa: ");
        Product p = productService.findById(id);
        if (p == null) {
            System.err.println("Không tìm thấy sản phẩm với ID: " + id);
            return;
        }
        if (InputValidator.getYesNo("Bạn có chắc chắn muốn xóa sản phẩm " + p.getName() + "?")) {
            if (productService.deleteProduct(id)) {
                System.out.println("Xóa thành công!");
            } else {
                System.err.println("Xóa thất bại.");
            }
        } else {
            System.out.println("Hủy xóa.");
        }
    }

    private void searchMenu() {
        do {
            System.out.println("========== TÌM KIẾM SẢN PHẨM ==========");
            System.out.println("1. Theo tên sản phẩm (gần đúng)");
            System.out.println("2. Theo nhãn hàng (Brand)");
            System.out.println("3. Theo khoảng giá");
            System.out.println("4. Theo hàng tồn kho");
            System.out.println("0. Quay lại");
            int choice = InputValidator.getInt("Lựa chọn: ");
            List<Product> results = null;
            switch (choice) {
                case 1:
                    String keyword = InputValidator.getNonEmptyString("Nhập từ khóa tên: ");
                    results = productService.searchByName(keyword);
                    break;
                case 2:
                    String brand = InputValidator.getNonEmptyString("Nhập hãng: ");
                    results = productService.searchByBrand(brand);
                    break;
                case 3:
                    BigDecimal min = BigDecimal.valueOf(InputValidator.getDouble("Giá thấp nhất: "));
                    BigDecimal max = BigDecimal.valueOf(InputValidator.getDouble("Giá cao nhất: "));
                    results = productService.searchByPriceRange(min, max);
                    break;
                case 4:
                    results = productService.searchByStockAvailable();
                    break;
                case 0:
                    return;
                default:
                    System.err.println("Lựa chọn không hợp lệ!");
            }
            if (results != null) {
                if (results.isEmpty()) {
                    System.out.println("Không tìm thấy sản phẩm nào.");
                } else {
                    System.out.println("Kết quả tìm kiếm:");
                    for (Product p : results) {
                        System.out.println(p);
                    }
                }
            }
            System.out.println("Nhấn Enter để tiếp tục...");
            try { System.in.read(); } catch (Exception e) {}
        } while (true);
    }
}
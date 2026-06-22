package business;

import model.Product;
import java.math.BigDecimal;
import java.util.List;

public interface IProductService {
    List<Product> findAll();
    Product findById(int id);
    boolean addProduct(Product product);
    boolean updateProduct(Product product);
    boolean deleteProduct(int id);
    boolean updateStock(int productId, int newStock);

    List<Product> searchByName(String keyword);
    List<Product> searchByBrand(String brand);
    List<Product> searchByPriceRange(BigDecimal min, BigDecimal max);
    List<Product> searchByStockAvailable();
}
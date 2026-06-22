package dao;

import model.Product;
import java.util.List;

public interface IProductDAO {
    List<Product> findAll();
    Product findById(int id);
    boolean save(Product product);
    boolean update(Product product);
    boolean deleteById(int id);
    boolean updateStock(int productId, int newStock);
}
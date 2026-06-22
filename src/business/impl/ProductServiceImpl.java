package business.impl;

import business.IProductService;
import dao.IProductDAO;
import dao.impl.ProductDAOImpl;
import model.Product;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

public class ProductServiceImpl implements IProductService {
    private IProductDAO productDAO = new ProductDAOImpl();

    @Override
    public List<Product> findAll() {
        return productDAO.findAll();
    }

    @Override
    public Product findById(int id) {
        return productDAO.findById(id);
    }

    @Override
    public boolean addProduct(Product product) {
        return productDAO.save(product);
    }

    @Override
    public boolean updateProduct(Product product) {
        return productDAO.update(product);
    }

    @Override
    public boolean deleteProduct(int id) {
        return productDAO.deleteById(id);
    }

    @Override
    public boolean updateStock(int productId, int newStock) {
        return productDAO.updateStock(productId, newStock);
    }

    @Override
    public List<Product> searchByName(String keyword) {
        List<Product> all = productDAO.findAll();
        return all.stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> searchByBrand(String brand) {
        List<Product> all = productDAO.findAll();
        return all.stream()
                .filter(p -> p.getBrand().toLowerCase().contains(brand.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> searchByPriceRange(BigDecimal min, BigDecimal max) {
        List<Product> all = productDAO.findAll();
        return all.stream()
                .filter(p -> p.getPrice().compareTo(min) >= 0 && p.getPrice().compareTo(max) <= 0)
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> searchByStockAvailable() {
        List<Product> all = productDAO.findAll();
        return all.stream()
                .filter(p -> p.getStock() > 0)
                .collect(Collectors.toList());
    }
}
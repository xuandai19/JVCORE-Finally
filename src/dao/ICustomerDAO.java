package dao;

import model.Customer;
import java.util.List;

public interface ICustomerDAO {
    Customer findByEmail(String email);
    Customer findById(int id);
    List<Customer> findAll();
    boolean save(Customer customer);
    boolean update(Customer customer);
    boolean deleteById(int id);
}
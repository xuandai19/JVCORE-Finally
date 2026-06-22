package business;

import model.Customer;
import java.util.List;

public interface ICustomerService {
    List<Customer> findAll();
    Customer findById(int id);
    boolean addCustomer(Customer customer);
    boolean updateCustomer(Customer customer);
    boolean deleteCustomer(int id);
    Customer findByEmail(String email);
}
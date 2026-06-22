package business.impl;

import business.ICustomerService;
import dao.ICustomerDAO;
import dao.impl.CustomerDAOImpl;
import model.Customer;

import java.util.List;

public class CustomerServiceImpl implements ICustomerService {
    private ICustomerDAO customerDAO = new CustomerDAOImpl();

    @Override
    public List<Customer> findAll() {
        return customerDAO.findAll();
    }

    @Override
    public Customer findById(int id) {
        return customerDAO.findById(id);
    }

    @Override
    public boolean addCustomer(Customer customer) {
        customer.setRole("CUSTOMER");
        return customerDAO.save(customer);
    }

    @Override
    public boolean updateCustomer(Customer customer) {
        return customerDAO.update(customer);
    }

    @Override
    public boolean deleteCustomer(int id) {
        return customerDAO.deleteById(id);
    }

    @Override
    public Customer findByEmail(String email) {
        return customerDAO.findByEmail(email);
    }
}
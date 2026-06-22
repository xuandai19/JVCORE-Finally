package business.impl;

import business.IAuthService;
import dao.ICustomerDAO;
import dao.impl.CustomerDAOImpl;
import model.Customer;
import utils.PasswordUtil;

public class AuthServiceImpl implements IAuthService {
    private ICustomerDAO customerDAO = new CustomerDAOImpl();

    @Override
    public Customer login(String email, String password) {
        Customer customer = customerDAO.findByEmail(email);
        if (customer != null && PasswordUtil.checkPassword(password, customer.getPassword())) {
            return customer;
        }
        return null;
    }

    @Override
    public boolean register(Customer customer) {
        if (customer.getRole() == null || customer.getRole().isEmpty()) {
            customer.setRole("CUSTOMER");
        }
        return customerDAO.save(customer);
    }
}
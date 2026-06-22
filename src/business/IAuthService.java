package business;

import model.Customer;

public interface IAuthService {
    Customer login(String email, String password);
    boolean register(Customer customer);
}
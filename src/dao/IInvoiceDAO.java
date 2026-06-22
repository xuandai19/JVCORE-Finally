package dao;

import model.Invoice;
import java.util.List;

public interface IInvoiceDAO {
    Invoice save(Invoice invoice);
    Invoice findById(int id);
    List<Invoice> findAll();
    List<Invoice> findByCustomerId(int customerId);
}
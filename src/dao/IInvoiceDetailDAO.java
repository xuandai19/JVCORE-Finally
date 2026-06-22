package dao;

import model.InvoiceDetail;
import java.util.List;

public interface IInvoiceDetailDAO {
    boolean save(InvoiceDetail detail);
    List<InvoiceDetail> findByInvoiceId(int invoiceId);
}
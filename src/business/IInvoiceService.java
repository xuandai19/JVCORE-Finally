package business;

import model.Invoice;
import model.InvoiceDetail;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public interface IInvoiceService {
    // Tạo hóa đơn
    boolean createInvoice(int customerId, List<InvoiceDetail> details);
    List<Invoice> getAllInvoices();
    Invoice getInvoiceById(int id);
    List<InvoiceDetail> getInvoiceDetails(int invoiceId);

    // Tìm kiếm
    List<Invoice> searchByCustomerName(String keyword);
    List<Invoice> searchByDate(Date date);

    // Thống kê doanh thu
    BigDecimal getRevenueByDate(Date date);
    BigDecimal getRevenueByMonth(int month, int year);
    BigDecimal getRevenueByYear(int year);
}
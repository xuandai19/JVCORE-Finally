package business.impl;

import business.IInvoiceService;
import business.IProductService;
import dao.*;
import dao.impl.*;
import model.Invoice;
import model.InvoiceDetail;
import model.Product;
import model.Customer;
import utils.DatabaseConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class InvoiceServiceImpl implements IInvoiceService {
    private IInvoiceDAO invoiceDAO = new InvoiceDAOImpl();
    private IInvoiceDetailDAO invoiceDetailDAO = new InvoiceDetailDAOImpl();
    private IProductDAO productDAO = new ProductDAOImpl();
    private ICustomerDAO customerDAO = new CustomerDAOImpl();

    @Override
    public boolean createInvoice(int customerId, List<InvoiceDetail> details) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);

            // 1. Tính tổng tiền
            BigDecimal total = BigDecimal.ZERO;
            for (InvoiceDetail detail : details) {
                Product p = productDAO.findById(detail.getProductId());
                if (p == null) {
                    throw new SQLException("Sản phẩm ID " + detail.getProductId() + " không tồn tại");
                }
                if (p.getStock() < detail.getQuantity()) {
                    throw new SQLException("Sản phẩm " + p.getName() + " chỉ còn " + p.getStock() + " sản phẩm");
                }
                detail.setUnitPrice(p.getPrice());
                total = total.add(p.getPrice().multiply(BigDecimal.valueOf(detail.getQuantity())));
            }

            // 2. Tạo invoice
            Invoice invoice = new Invoice();
            invoice.setCustomerId(customerId);
            invoice.setTotalAmount(total);
            invoice = invoiceDAO.save(invoice);
            if (invoice == null) throw new SQLException("Không thể tạo hóa đơn");

            // 3. Lưu chi tiết và cập nhật stock
            for (InvoiceDetail detail : details) {
                detail.setInvoiceId(invoice.getId());
                invoiceDetailDAO.save(detail);
                Product p = productDAO.findById(detail.getProductId());
                p.setStock(p.getStock() - detail.getQuantity());
                productDAO.update(p);
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            }
            System.err.println("Lỗi tạo hóa đơn: " + e.getMessage());
            return false;
        } finally {
            if (conn != null) {
                try { conn.setAutoCommit(true); conn.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    @Override
    public List<Invoice> getAllInvoices() {
        return invoiceDAO.findAll();
    }

    @Override
    public Invoice getInvoiceById(int id) {
        return invoiceDAO.findById(id);
    }

    @Override
    public List<InvoiceDetail> getInvoiceDetails(int invoiceId) {
        return invoiceDetailDAO.findByInvoiceId(invoiceId);
    }

    @Override
    public List<Invoice> searchByCustomerName(String keyword) {
        List<Invoice> all = invoiceDAO.findAll();
        return all.stream()
                .filter(inv -> {
                    Customer customer = customerDAO.findById(inv.getCustomerId());
                    return customer != null && customer.getName().toLowerCase().contains(keyword.toLowerCase());
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<Invoice> searchByDate(Date date) {
        List<Invoice> all = invoiceDAO.findAll();
        return all.stream()
                .filter(inv -> {
                    Date invDate = inv.getCreatedAt();
                    // So sánh năm, tháng, ngày
                    return invDate != null &&
                            invDate.getYear() == date.getYear() &&
                            invDate.getMonth() == date.getMonth() &&
                            invDate.getDate() == date.getDate();
                })
                .collect(Collectors.toList());
    }

    // Thống kê doanh thu theo ngày
    @Override
    public BigDecimal getRevenueByDate(Date date) {
        return searchByDate(date).stream()
                .map(Invoice::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // Thống kê doanh thu theo tháng
    @Override
    public BigDecimal getRevenueByMonth(int month, int year) {
        List<Invoice> all = invoiceDAO.findAll();
        return all.stream()
                .filter(inv -> {
                    Date d = inv.getCreatedAt();
                    return d != null && d.getMonth() + 1 == month && d.getYear() + 1900 == year;
                })
                .map(Invoice::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // Thống kê doanh thu theo năm
    @Override
    public BigDecimal getRevenueByYear(int year) {
        List<Invoice> all = invoiceDAO.findAll();
        return all.stream()
                .filter(inv -> {
                    Date d = inv.getCreatedAt();
                    return d != null && d.getYear() + 1900 == year;
                })
                .map(Invoice::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
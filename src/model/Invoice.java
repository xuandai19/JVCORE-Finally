package model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Invoice {
    private int id;
    private int customerId;
    private Timestamp createdAt;
    private BigDecimal totalAmount;

    public Invoice() {}

    public Invoice(int id, int customerId, Timestamp createdAt, BigDecimal totalAmount) {
        this.id = id;
        this.customerId = customerId;
        this.createdAt = createdAt;
        this.totalAmount = totalAmount;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }
    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    @Override
    public String toString() {
        return String.format("Mã HĐ: %d | KH ID: %d | Ngày: %s | Tổng tiền: %.2f",
                id, customerId, createdAt != null ? createdAt.toString() : "", totalAmount);
    }
}
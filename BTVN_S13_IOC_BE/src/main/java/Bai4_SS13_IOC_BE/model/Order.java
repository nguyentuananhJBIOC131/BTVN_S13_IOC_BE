package Bai4_SS13_IOC_BE.model;

public class Order {
    private String orderCode; // Ma don hang (Vi du: Od0001)
    private String customerName; // Ten khach hang

    public Order(String orderCode, String customerName) {
        this.orderCode = orderCode;
        this.customerName = customerName;
    }

    public String getOrderCode() {
        return orderCode;
    }

    public String getCustomerName() {
        return customerName;
    }

    @Override
    public String toString() {
        return "Ma don hang: " + orderCode + ", Ten khach hang: " + customerName;
    }
}

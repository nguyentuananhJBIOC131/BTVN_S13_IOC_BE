package Bai3_SS13_IOC_BE.model;

public class Invoice {
    private String idCode; // Ma hoa don (Vi du: H00001)
    private double amount; // So tien

    public Invoice(String idCode, double amount) {
        this.idCode = idCode;
        this.amount = amount;
    }

    public String getIdCode() {
        return idCode;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return "Ma hoa don: " + idCode + ", So tien: " + amount;
    }
}

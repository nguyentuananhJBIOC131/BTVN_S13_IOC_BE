package Bai3_SS13_IOC_BE.business;

import Bai3_SS13_IOC_BE.model.Invoice;
import java.util.ArrayList;

public class InvoiceManager implements Manage<Invoice> {
    private ArrayList<Invoice> invoiceList = new ArrayList<>();

    @Override
    public void add(Invoice item) {
        invoiceList.add(item);
    }

    @Override
    public void update(int index, Invoice item) {
        if (index >= 0 && index < invoiceList.size()) {
            invoiceList.set(index, item);
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < invoiceList.size()) {
            invoiceList.remove(index);
        }
    }

    @Override
    public void display() {
        if (invoiceList.isEmpty()) {
            System.out.println("Danh sach hoa don trong.");
        } else {
            // Hien thi kem theo so thu tu (ID tu tang tu 1 de nguoi dung chon sua/xoa)
            for (int i = 0; i < invoiceList.size(); i++) {
                System.out.println((i + 1) + ". ID : " + (i + 1) + " , " + invoiceList.get(i).toString());
            }
        }
    }

    public ArrayList<Invoice> getInvoiceList() {
        return invoiceList;
    }

    // Lay so luong hoa don hien tai
    public int getSize() {
        return invoiceList.size();
    }
}

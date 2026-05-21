package Bai4_SS13_IOC_BE.business;

import Bai4_SS13_IOC_BE.model.Order;
import java.util.ArrayList;

public class OrderManager implements Manage<Order> {
    private ArrayList<Order> orderList = new ArrayList<>();

    @Override
    public void add(Order item) {
        orderList.add(item);
    }

    @Override
    public void update(int index, Order item) {
        if (index >= 0 && index < orderList.size()) {
            orderList.set(index, item);
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < orderList.size()) {
            orderList.remove(index);
        }
    }

    @Override
    public void display() {
        if (orderList.isEmpty()) {
            System.out.println("Danh sach don hang trong.");
        } else {
            for (int i = 0; i < orderList.size(); i++) {
                System.out.println((i + 1) + ". " + orderList.get(i).toString());
            }
        }
    }
    public int findIndexByCode(String code) {
        for (int i = 0; i < orderList.size(); i++) {
            if (orderList.get(i).getOrderCode().equalsIgnoreCase(code)) {
                return i;
            }
        }
        return -1;
    }

    public int getSize() {
        return orderList.size();
    }
}
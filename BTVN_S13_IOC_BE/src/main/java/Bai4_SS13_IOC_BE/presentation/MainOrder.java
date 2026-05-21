package Bai4_SS13_IOC_BE.presentation;

import Bai4_SS13_IOC_BE.business.OrderManager;
import Bai4_SS13_IOC_BE.model.Order;
import java.util.Scanner;

public class MainOrder {
    private static OrderManager manager = new OrderManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("MENU QUAN LY DON HANG");
            System.out.println("1. Them don hang");
            System.out.println("2. Sua don hang");
            System.out.println("3. Xoa don hang");
            System.out.println("4. Hien thi danh sach don hang");
            System.out.println("5. Thoat");
            System.out.print("Lua chon cua ban: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Vui long nhap so hop le!");
                choice = 0;
            }

            switch (choice) {
                case 1:
                    String code = getValidString("Nhap ma don hang: ");
                    String name = getValidString("Nhap ten khach hang: ");

                    Order newOrder = new Order(code, name);
                    manager.add(newOrder);
                    System.out.println("Don hang da duoc them thanh cong.");
                    break;

                case 2:
                    manager.display();
                    if (manager.getSize() == 0) break;

                    System.out.print("Nhap ma don hang can sua: ");
                    String codeEdit = scanner.nextLine().trim();
                    int indexEdit = manager.findIndexByCode(codeEdit);

                    if (indexEdit != -1) {
                        String newCode = getValidString("Nhap ma don hang moi: ");
                        String newName = getValidString("Nhap ten khach hang moi: ");

                        Order updatedOrder = new Order(newCode, newName);
                        manager.update(indexEdit, updatedOrder);
                        System.out.println("Don hang da duoc sua thanh cong.");
                    } else {
                        System.out.println("Khong tim thay ma don hang hoac don hang khong ton tai!");
                    }
                    break;

                case 3:
                    manager.display();
                    if (manager.getSize() == 0) break;

                    System.out.print("Nhap ma don hang can xoa: ");
                    String codeDel = scanner.nextLine().trim();
                    int indexDel = manager.findIndexByCode(codeDel);

                    if (indexDel != -1) {
                        manager.delete(indexDel);
                        System.out.println("Don hang da duoc xoa thanh cong.");
                    } else {
                        System.out.println("Khong tim thay ma don hang hoac don hang khong ton tai!");
                    }
                    break;

                case 4:
                    System.out.println("MENU QUAN LY DON HANG");
                    manager.display();
                    break;
            }
        } while (choice != 5);
    }

    private static String getValidString(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Vui long ko de trong !");
            } else {
                return input;
            }
        }
    }
}

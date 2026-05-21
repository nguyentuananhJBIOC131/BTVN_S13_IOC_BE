package Bai3_SS13_IOC_BE.presentation;

import Bai3_SS13_IOC_BE.business.InvoiceManager;
import Bai3_SS13_IOC_BE.model.Invoice;
import java.util.Scanner;

public class MainInvoice {
    private static InvoiceManager manager = new InvoiceManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("MENU QUAN LY HOA DON");
            System.out.println("1. Them hoa don");
            System.out.println("2. Sua hoa don");
            System.out.println("3. Xoa hoa don");
            System.out.println("4. Hien thi danh sach hoa don");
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
                    String idCode = getValidString("Nhap ma hoa don: ");
                    double amount = getValidAmount("Nhap so tien: ");

                    Invoice newInvoice = new Invoice(idCode, amount);
                    manager.add(newInvoice);
                    System.out.println("Hoa don da duoc them thanh cong.");
                    break;

                case 2:
                    manager.display();
                    if (manager.getSize() == 0) break;

                    int idEdit = getValidInt("Nhap id hoa don can sua: ");
                    int indexEdit = idEdit - 1; // Chuyen tu ID hien thi ve index trong mang (0-indexed)

                    if (indexEdit >= 0 && indexEdit < manager.getSize()) {
                        String newIdCode = getValidString("Nhap ma hoa don moi: ");
                        double newAmount = getValidAmount("Nhap so tien moi: ");

                        Invoice updatedInvoice = new Invoice(newIdCode, newAmount);
                        manager.update(indexEdit, updatedInvoice);
                        System.out.println("Hoa don da duoc sua thanh cong.");
                    } else {
                        System.out.println("Khong tim thay hoa don nao co id = " + idEdit);
                    }
                    break;

                case 3:
                    manager.display();
                    if (manager.getSize() == 0) break;

                    int idDel = getValidInt("Nhap id hoa don can xoa: ");
                    int indexDel = idDel - 1;

                    if (indexDel >= 0 && indexDel < manager.getSize()) {
                        manager.delete(indexDel);
                        System.out.println("Hoa don da duoc xoa thanh cong.");
                    } else {
                        System.out.println("Khong tim thay hoa don nao co id = " + idDel);
                    }
                    break;

                case 4:
                    System.out.println("MENU QUAN LY HOA DON");
                    manager.display();
                    break;
            }
        } while (choice != 5);
    }

    // Kiem tra chuoi nhap vao khong duoc de trong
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

    private static double getValidAmount(String prompt) {
        double value;
        while (true) {
            System.out.print(prompt);
            try {
                value = Double.parseDouble(scanner.nextLine().trim());
                if (value < 0) {
                    System.out.println("Vui long nhap so thuc >= 0 !");
                } else {
                    return value;
                }
            } catch (Exception e) {
                System.out.println("Vui long nhap so thuc hop le!");
            }
        }
    }

    private static int getValidInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Vui long nhap so nguyen hop le!");
            }
        }
    }
}

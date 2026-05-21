package Bai1_SS13_IOC_BE.presentation;

import Bai1_SS13_IOC_BE.business.UserManager;
import Bai1_SS13_IOC_BE.model.Person;
import java.util.Scanner;

public class MainUserManagement {
    private static UserManager manager = new UserManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("MENU QUAN LY NGUOI DUNG");
            System.out.println("1. Thêm người dùng");
            System.out.println("2. Xóa người dùng");
            System.out.println("3. Hiển thị danh sách");
            System.out.println("4. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Vui long nhap so");
                choice = 0;
            }

            switch (choice) {
                case 1:
                    String name = getValidInput("Nhap ten: ");
                    String email = getValidInput("Nhap email: ");
                    String phone = getValidInput("Nhap so dien thoai: ");

                    Person p = new Person(name, email, phone);
                    manager.addUser(p);
                    System.out.println("Thêm thành công!");
                    break;

                case 2:
                    System.out.print("Nhap email can xoa: ");
                    String emailDel = scanner.nextLine();
                    if (manager.deleteUserByEmail(emailDel)) {
                        System.out.println("Da xoa thanh cong.");
                    } else {
                        System.out.println("Khong tim thay email nay.");
                    }
                    break;

                case 3:
                    System.out.println("DANH SACH NGUOI DUNG");
                    if (manager.getAllUsers().isEmpty()) {
                        System.out.println("Danh sach trong.");
                    } else {
                        for (Person user : manager.getAllUsers()) {
                            System.out.println(user);
                        }
                    }
                    break;
            }
        } while (choice != 4);
    }

    private static String getValidInput(String prompt) {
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
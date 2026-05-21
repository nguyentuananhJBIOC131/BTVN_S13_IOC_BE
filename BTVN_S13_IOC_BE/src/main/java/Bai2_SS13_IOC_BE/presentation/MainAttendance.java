package Bai2_SS13_IOC_BE.presentation;

import Bai2_SS13_IOC_BE.business.AttendanceManager;
import Bai2_SS13_IOC_BE.model.Student;
import java.util.Scanner;

public class MainAttendance {
    private static AttendanceManager manager = new AttendanceManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("MENU QUAN LY DIEM DANH");
            System.out.println("1. Them sinh vien");
            System.out.println("2. Sua sinh vien");
            System.out.println("3. Xoa sinh vien");
            System.out.println("4. Hien thi danh sach sinh vien");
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
                    int id = getValidInt("Nhap id sinh vien: ");
                    String name = getValidString("Nhap ten sinh vien: ");

                    Student newStudent = new Student(id, name);
                    manager.add(newStudent);
                    System.out.println("Sinh vien da duoc them thanh cong.");
                    break;

                case 2:
                    manager.display();
                    int idEdit = getValidInt("Nhap id sinh vien can sua: ");
                    int indexEdit = manager.findIndexById(idEdit);

                    if (indexEdit != -1) {
                        String newName = getValidString("Nhap ten moi sinh vien: ");
                        Student updatedStudent = new Student(idEdit, newName);
                        manager.update(indexEdit, updatedStudent);
                        System.out.println("Sinh vien da duoc sua thanh cong.");
                    } else {
                        System.out.println("Khong tim thay sinh vien co ID nay!");
                    }
                    break;

                case 3:
                    manager.display();
                    int idDel = getValidInt("Nhap id sinh vien can xoa: ");
                    int indexDel = manager.findIndexById(idDel);

                    if (indexDel != -1) {
                        manager.delete(indexDel);
                        System.out.println("Da xoa thanh cong sinh vien !");
                    } else {
                        System.out.println("Khong tim thay sinh vien co ID nay!");
                    }
                    break;

                case 4:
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
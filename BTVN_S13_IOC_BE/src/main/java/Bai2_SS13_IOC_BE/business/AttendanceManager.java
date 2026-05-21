package Bai2_SS13_IOC_BE.business;

import Bai2_SS13_IOC_BE.model.Student;
import java.util.ArrayList;

public class AttendanceManager implements Manage<Student> {
    private ArrayList<Student> studentList = new ArrayList<>();

    @Override
    public void add(Student item) {
        studentList.add(item);
    }

    @Override
    public void update(int index, Student item) {
        if (index >= 0 && index < studentList.size()) {
            studentList.set(index, item);
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < studentList.size()) {
            studentList.remove(index);
        }
    }

    @Override
    public void display() {
        if (studentList.isEmpty()) {
            System.out.println("Danh sach sinh vien trong.");
        } else {
            for (Student s : studentList) {
                System.out.println(s.toString());
            }
        }
    }

    public int findIndexById(int id) {
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }
}
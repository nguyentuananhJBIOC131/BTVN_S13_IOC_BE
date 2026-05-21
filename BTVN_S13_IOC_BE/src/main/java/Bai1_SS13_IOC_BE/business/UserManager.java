package Bai1_SS13_IOC_BE.business;

import Bai1_SS13_IOC_BE.model.Person;
import java.util.LinkedList;
import java.util.List;

public class UserManager {
    private LinkedList<Person> userList = new LinkedList<>();

    public void addUser(Person p) {
        userList.add(p);
    }

    public boolean deleteUserByEmail(String email) {
        for (int i = 0; i < userList.size(); i++) {
            if (userList.get(i).getEmail().equalsIgnoreCase(email)) {
                userList.remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Person> getAllUsers() {
        return userList;
    }
}
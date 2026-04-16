package models;

public class Admin extends User {

    public Admin(String username, String password) {
        super(username, password);
    }

    public void showAdminMenu() {
        System.out.println("Admin Panel Accessed");
    }
}
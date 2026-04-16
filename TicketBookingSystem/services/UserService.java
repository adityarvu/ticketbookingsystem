package services;

import models.User;
import utils.FileHandler;
import java.util.*;

public class UserService {

    private final String FILE = "data/users.txt";

    // 🔐 REGISTER USER
    public boolean register(String username, String password) {

        if (username == null || username.isEmpty() ||
            password == null || password.isEmpty()) {
            return false;
        }

        List<String> users = FileHandler.read(FILE);

        // ❌ Check duplicate user
        for (String u : users) {
            String[] data = u.split(",");
            if (data.length >= 2 && data[0].equals(username)) {
                return false; // username already exists
            }
        }

        FileHandler.write(FILE, username + "," + password);
        return true;
    }

    // 🔓 LOGIN USER
    public User login(String username, String password) {

        List<String> users = FileHandler.read(FILE);

        for (String u : users) {

            String[] data = u.split(",");

            if (data.length >= 2 &&
                data[0].equals(username) &&
                data[1].equals(password)) {

                return new User(username, password);
            }
        }

        return null;
    }
}
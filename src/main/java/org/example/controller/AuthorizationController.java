package org.example.controller;

import org.example.dao.UserDAO;
import org.example.model.User;
import org.example.util.PasswordUtil;

import java.sql.SQLException;

public class AuthorizationController {

    public static boolean isEmptyAccept(String login, String password) {
        return login == null || login.trim().isEmpty() ||
               password == null || password.trim().isEmpty();
    }

    public static int getAccept(String login, String password) {
        if (isEmptyAccept(login, password)) {
            return 0;
        }

        try {
            UserDAO userDAO = new UserDAO();
            User user = userDAO.findByLogin(login);

            if (user == null) {
                return 0;
            }

            String hashedPassword = PasswordUtil.hashSHA256(password);
            if (!hashedPassword.equals(user.getPassword())) {
                return 0;
            }

            switch (user.getRole().getName()) {
                case "admin":
                    return 1;
                case "center_admin":
                    return 2;
                case "user":
                    return 3;
                case "guest":
                    return 4;
                default:
                    return 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
}
package com.university.lms.service;

import com.university.lms.dao.UserDAO;
import com.university.lms.model.User;

public class AuthService {
    private final UserDAO userDAO;
    private User loggedInUser;

    public AuthService() {
        this.userDAO = new UserDAO();
    }

    public User login(String username, String password) {
        User user = userDAO.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            this.loggedInUser = user;
            return user;
        }
        return null;
    }

    public void logout() {
        this.loggedInUser = null;
    }

    public User getLoggedInUser() {
        return loggedInUser;
    }
}

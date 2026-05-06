package com.university.lms;

import com.university.lms.dao.BookDAO;
import com.university.lms.dao.UserDAO;
import com.university.lms.model.Book;
import com.university.lms.model.Member;
import com.university.lms.model.User;
import com.university.lms.util.UIHelpers;
import javafx.application.Application;
import javafx.stage.Stage;

import java.util.Arrays;
import java.util.List;

public class MainApplication extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Ensure default users exist for testing
        seedDatabase();

        UIHelpers.navigate(primaryStage, "/fxml/LoginView.fxml", "BBAU Library Login");
    }

    private void seedDatabase() {
        UserDAO userDAO = new UserDAO();
        BookDAO bookDAO = new BookDAO();
        
        // Seed Admin
        if (userDAO.findByUsername("admin") == null) {
            User admin = new User("admin", "admin123", "System Admin", "ADMIN");
            userDAO.insert(admin);
        }

        // Seed Student
        if (userDAO.findByUsername("student") == null) {
            Member student = new Member("student", "student123", "John Doe", "BBAU12345");
            userDAO.insert(student);
        }

        // Seed Engineering Books (2 for each department)
        List<Book> engineeringBooks = Arrays.asList(
            // Computer Science
            new Book("978-0131103627", "The C Programming Language", "Brian W. Kernighan", 45.0, 5),
            new Book("978-0262033848", "Introduction to Algorithms", "Thomas H. Cormen", 85.0, 3),
            // Civil Engineering
            new Book("978-0073398136", "Design of Concrete Structures", "David Darwin", 120.0, 4),
            new Book("978-0132368686", "Structural Analysis", "R. C. Hibbeler", 150.0, 3),
            // Mechanical Engineering
            new Book("978-0073398204", "Shigley's Mechanical Engineering Design", "Richard Budynas", 110.0, 5),
            new Book("978-1118164297", "Fundamentals of Thermodynamics", "Claus Borgnakke", 105.0, 4),
            // Electrical Engineering
            new Book("978-0073380469", "Fundamentals of Electric Circuits", "Charles Alexander", 95.0, 6),
            new Book("978-0133281869", "Electric Machinery Fundamentals", "Stephen J. Chapman", 130.0, 3),
            // Electronics and Communication Engineering
            new Book("978-0134732220", "Microelectronic Circuits", "Adel S. Sedra", 140.0, 5),
            new Book("978-0072970533", "Digital Communications", "John Proakis", 115.0, 4)
        );

        for (Book book : engineeringBooks) {
            if (bookDAO.findByIsbn(book.getIsbn()) == null) {
                bookDAO.insert(book);
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}

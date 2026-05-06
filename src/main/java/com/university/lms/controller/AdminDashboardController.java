package com.university.lms.controller;

import com.university.lms.dao.BookDAO;
import com.university.lms.model.Book;
import com.university.lms.util.UIHelpers;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.Node;
import javafx.stage.Stage;

import java.util.List;

public class AdminDashboardController {

    @FXML private TextField isbnField;
    @FXML private TextField titleField;
    @FXML private TextField authorField;
    @FXML private TextField priceField;
    @FXML private TextField copiesField;
    @FXML private Label statusLabel;
    @FXML private TableView<Book> bookTable;

    private BookDAO bookDAO;
    private ObservableList<Book> bookList;

    public void initialize() {
        bookDAO = new BookDAO();
        loadBooks();
    }

    private void loadBooks() {
        List<Book> books = bookDAO.findAll();
        bookList = FXCollections.observableArrayList(books);
        bookTable.setItems(bookList);
    }

    @FXML
    private void handleAddBook() {
        try {
            String isbn = isbnField.getText();
            String title = titleField.getText();
            String author = authorField.getText();
            double price = Double.parseDouble(priceField.getText());
            int copies = Integer.parseInt(copiesField.getText());

            Book newBook = new Book(isbn, title, author, price, copies);
            bookDAO.insert(newBook);
            
            statusLabel.setText("Book added successfully!");
            statusLabel.setStyle("-fx-text-fill: green;");
            
            // Clear fields
            isbnField.clear(); titleField.clear(); authorField.clear();
            priceField.clear(); copiesField.clear();
            
            loadBooks(); // Refresh table
        } catch (NumberFormatException e) {
            statusLabel.setText("Invalid price or copies format.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }

    @FXML
    private void handleDeleteBook() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            bookDAO.delete(selected.getId());
            statusLabel.setText("Book deleted.");
            statusLabel.setStyle("-fx-text-fill: green;");
            loadBooks();
        } else {
            statusLabel.setText("Please select a book to delete.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        UIHelpers.navigate(stage, "/fxml/LoginView.fxml", "BBAU Library Login");
    }
}

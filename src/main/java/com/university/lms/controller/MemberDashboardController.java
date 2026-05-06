package com.university.lms.controller;

import com.university.lms.dao.BookDAO;
import com.university.lms.dao.LoanDAO;
import com.university.lms.model.Book;
import com.university.lms.model.Loan;
import com.university.lms.model.User;
import com.university.lms.service.LibraryService;
import com.university.lms.util.UIHelpers;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.Node;
import javafx.stage.Stage;

import java.util.List;

public class MemberDashboardController {

    @FXML private Label welcomeLabel;
    @FXML private TextField searchField;
    @FXML private TableView<Book> bookTable;
    @FXML private TableView<Loan> loanTable;
    @FXML private Label statusLabel;
    @FXML private Label fineLabel;

    private BookDAO bookDAO;
    private LoanDAO loanDAO;
    private LibraryService libraryService;
    private User loggedInUser;

    public void initialize() {
        bookDAO = new BookDAO();
        loanDAO = new LoanDAO();
        libraryService = new LibraryService();
        
        // Use Platform.runLater to get the stage and user data after initialization
        javafx.application.Platform.runLater(() -> {
            Stage stage = (Stage) welcomeLabel.getScene().getWindow();
            loggedInUser = (User) stage.getUserData();
            if (loggedInUser != null) {
                welcomeLabel.setText("Welcome, " + loggedInUser.getName() + "!");
                loadBooks();
                loadLoans();
            }
        });
    }

    private void loadBooks() {
        List<Book> books = bookDAO.findAll();
        bookTable.setItems(FXCollections.observableArrayList(books));
    }

    private void loadLoans() {
        if (loggedInUser != null) {
            List<Loan> loans = loanDAO.findActiveLoansByMember(loggedInUser.getId());
            loanTable.setItems(FXCollections.observableArrayList(loans));
        }
    }

    @FXML
    private void handleSearch() {
        String query = searchField.getText();
        List<Book> books = bookDAO.searchByTitle(query);
        bookTable.setItems(FXCollections.observableArrayList(books));
    }

    @FXML
    private void handleIssueBook() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                libraryService.issueBook(loggedInUser.getId(), selected.getId());
                statusLabel.setText("Book issued successfully!");
                statusLabel.setStyle("-fx-text-fill: green;");
                loadBooks(); // refresh available copies
                loadLoans(); // refresh active loans
            } catch (Exception e) {
                statusLabel.setText("Error: " + e.getMessage());
                statusLabel.setStyle("-fx-text-fill: red;");
            }
        } else {
            statusLabel.setText("Please select a book to issue.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }

    @FXML
    private void handleReturnBook() {
        Loan selected = loanTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                double fine = libraryService.returnBook(selected.getId());
                if (fine > 0) {
                    fineLabel.setText(String.format("Book returned. Fine charged: $%.2f", fine));
                } else {
                    fineLabel.setText("Book returned successfully with no fine.");
                    fineLabel.setStyle("-fx-text-fill: green;");
                }
                loadBooks();
                loadLoans();
            } catch (Exception e) {
                fineLabel.setText("Error: " + e.getMessage());
                fineLabel.setStyle("-fx-text-fill: red;");
            }
        } else {
            fineLabel.setText("Please select a loan to return.");
            fineLabel.setStyle("-fx-text-fill: red;");
        }
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        UIHelpers.navigate(stage, "/fxml/LoginView.fxml", "BBAU Library Login");
    }
}

package com.university.lms.service;

import com.university.lms.dao.BookDAO;
import com.university.lms.dao.LoanDAO;
import com.university.lms.dao.UserDAO;
import com.university.lms.model.Book;
import com.university.lms.model.Loan;
import com.university.lms.model.Member;
import org.bson.types.ObjectId;

import java.time.LocalDate;

public class LibraryService {
    private final BookDAO bookDAO;
    private final LoanDAO loanDAO;
    private final UserDAO userDAO;

    public LibraryService() {
        this.bookDAO = new BookDAO();
        this.loanDAO = new LoanDAO();
        this.userDAO = new UserDAO();
    }

    public void issueBook(ObjectId memberId, ObjectId bookId) throws Exception {
        Member member = userDAO.findMemberById(memberId);
        if (member == null) {
            throw new Exception("Member not found.");
        }

        if (!member.isEligibleForBorrowing()) {
            throw new Exception("Member is not eligible for borrowing (max 2 books).");
        }

        Book book = bookDAO.findById(bookId);
        if (book == null || book.getAvailableCopies() <= 0) {
            throw new Exception("Book is not available.");
        }

        // 1. Create Loan
        Loan loan = new Loan(bookId, memberId, LocalDate.now());
        loanDAO.insert(loan);

        // 2. Update Book Inventory
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookDAO.update(book);

        // 3. Update Member Active Loans
        member.setActiveLoansCount(member.getActiveLoansCount() + 1);
        userDAO.updateMember(member);
    }

    public double returnBook(ObjectId loanId) throws Exception {
        Loan loan = loanDAO.findById(loanId);
        if (loan == null || "RETURNED".equals(loan.getStatus())) {
            throw new Exception("Invalid or already returned loan.");
        }

        Book book = bookDAO.findById(loan.getBookId());
        Member member = userDAO.findMemberById(loan.getMemberId());

        if (book == null || member == null) {
            throw new Exception("Data integrity error.");
        }

        LocalDate actualReturnDate = LocalDate.now();
        loan.setReturnDate(actualReturnDate);
        loan.setStatus("RETURNED");
        
        // Calculate fine
        double fine = loan.calculateFine(book.getPrice(), actualReturnDate);

        // Update records
        loanDAO.update(loan);

        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookDAO.update(book);

        member.setActiveLoansCount(member.getActiveLoansCount() - 1);
        userDAO.updateMember(member);

        return fine;
    }
}

package com.university.lms.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;

import java.time.LocalDate;

public class Loan {
    @BsonId
    private ObjectId id;

    @BsonProperty("bookId")
    private ObjectId bookId;

    @BsonProperty("memberId")
    private ObjectId memberId;

    @BsonProperty("issueDate")
    private LocalDate issueDate;

    @BsonProperty("dueDate")
    private LocalDate dueDate;

    @BsonProperty("returnDate")
    private LocalDate returnDate;

    @BsonProperty("status")
    private String status; // "ACTIVE" or "RETURNED"

    public Loan() {
    }

    public Loan(ObjectId bookId, ObjectId memberId, LocalDate issueDate) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = issueDate;
        this.dueDate = calculateDueDate(issueDate);
        this.status = "ACTIVE";
    }

    // Getters and Setters
    public ObjectId getId() { return id; }
    public void setId(ObjectId id) { this.id = id; }

    public ObjectId getBookId() { return bookId; }
    public void setBookId(ObjectId bookId) { this.bookId = bookId; }

    public ObjectId getMemberId() { return memberId; }
    public void setMemberId(ObjectId memberId) { this.memberId = memberId; }

    public LocalDate getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    /**
     * Business Logic: A book is issued for 40 days.
     */
    public static LocalDate calculateDueDate(LocalDate issueDate) {
        return issueDate.plusDays(40);
    }

    /**
     * Business Logic: Calculate fine if return date exceeds due date. Fine is 25% of book price.
     */
    public double calculateFine(double bookPrice, LocalDate actualReturnDate) {
        if (actualReturnDate.isAfter(this.dueDate)) {
            // Requirement: calculate a fine equal to 25% of the book's price
            return bookPrice * 0.25;
        }
        return 0.0;
    }
}

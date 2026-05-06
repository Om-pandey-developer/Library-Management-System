package com.university.lms.model;

import org.bson.codecs.pojo.annotations.BsonDiscriminator;
import org.bson.codecs.pojo.annotations.BsonProperty;

@BsonDiscriminator(key = "type", value = "Member")
public class Member extends User {

    @BsonProperty("studentId")
    private String studentId;

    @BsonProperty("activeLoansCount")
    private int activeLoansCount;

    public Member() {
        super();
    }

    public Member(String username, String password, String name, String studentId) {
        super(username, password, name, "STUDENT");
        this.studentId = studentId;
        this.activeLoansCount = 0;
    }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public int getActiveLoansCount() { return activeLoansCount; }
    public void setActiveLoansCount(int activeLoansCount) { this.activeLoansCount = activeLoansCount; }

    /**
     * Business Logic: A member cannot have more than 2 books borrowed at any time.
     */
    public boolean isEligibleForBorrowing() {
        return this.activeLoansCount < 2;
    }
}

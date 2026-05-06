package com.university.lms.dao;

import com.mongodb.client.MongoCollection;
import com.university.lms.model.Loan;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.and;
import static com.mongodb.client.model.Filters.eq;

public class LoanDAO {
    private final MongoCollection<Loan> collection;

    public LoanDAO() {
        this.collection = MongoConnection.getInstance().getDatabase().getCollection("loans", Loan.class);
    }

    public void insert(Loan loan) {
        collection.insertOne(loan);
    }

    public Loan findById(ObjectId id) {
        return collection.find(eq("_id", id)).first();
    }

    public List<Loan> findActiveLoansByMember(ObjectId memberId) {
        return collection.find(and(
                eq("memberId", memberId),
                eq("status", "ACTIVE")
        )).into(new ArrayList<>());
    }

    public void update(Loan loan) {
        collection.replaceOne(eq("_id", loan.getId()), loan);
    }
}

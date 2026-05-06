package com.university.lms.dao;

import com.mongodb.client.MongoCollection;
import com.university.lms.model.Member;
import com.university.lms.model.User;
import org.bson.types.ObjectId;

import static com.mongodb.client.model.Filters.eq;

public class UserDAO {
    private final MongoCollection<User> collection;

    public UserDAO() {
        this.collection = MongoConnection.getInstance().getDatabase().getCollection("users", User.class);
    }

    public void insert(User user) {
        collection.insertOne(user);
    }

    public User findByUsername(String username) {
        return collection.find(eq("username", username)).first();
    }

    public Member findMemberById(ObjectId id) {
        User user = collection.find(eq("_id", id)).first();
        if (user instanceof Member) {
            return (Member) user;
        }
        return null;
    }

    public void updateMember(Member member) {
        collection.replaceOne(eq("_id", member.getId()), member);
    }
}

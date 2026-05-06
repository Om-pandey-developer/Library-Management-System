package com.university.lms.dao;

import com.mongodb.client.MongoCollection;
import com.university.lms.model.Book;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Filters.regex;

public class BookDAO {
    private final MongoCollection<Book> collection;

    public BookDAO() {
        this.collection = MongoConnection.getInstance().getDatabase().getCollection("books", Book.class);
    }

    public void insert(Book book) {
        collection.insertOne(book);
    }

    public Book findById(ObjectId id) {
        return collection.find(eq("_id", id)).first();
    }

    public List<Book> findAll() {
        return collection.find().into(new ArrayList<>());
    }

    public List<Book> searchByTitle(String title) {
        return collection.find(regex("title", ".*" + title + ".*", "i")).into(new ArrayList<>());
    }

    public void update(Book book) {
        collection.replaceOne(eq("_id", book.getId()), book);
    }

    public void delete(ObjectId id) {
        collection.deleteOne(eq("_id", id));
    }

    public Book findByIsbn(String isbn) {
        return collection.find(eq("isbn", isbn)).first();
    }
}

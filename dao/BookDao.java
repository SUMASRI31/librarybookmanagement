package com.codegnan.dao;

import java.util.List;

import com.codegnan.exceptions.BookNotFoundException;
import com.codegnan.model.Book;

public interface BookDao {

    public void save(Book book);            // CREATE
    public List<Book> findAll();            // READ ALL
    
    public Book findById(int id) throws BookNotFoundException;   // READ by ID
    
    public Book update(Book book) throws BookNotFoundException;  // UPDATE
    
    public void deleteById(int id) throws BookNotFoundException; // DELETE

}

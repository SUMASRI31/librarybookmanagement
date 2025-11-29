package com.codegnan.service;

import java.util.List;

import com.codegnan.exceptions.BookNotFoundException;
import com.codegnan.model.Book;

public interface BookService {

    public void addBook(Book book);
    public List<Book> getAllBooks();
    public Book getBookById(int id) throws BookNotFoundException;
    public Book updateBook(Book book) throws BookNotFoundException;
    public void deleteBook(int id) throws BookNotFoundException;

}

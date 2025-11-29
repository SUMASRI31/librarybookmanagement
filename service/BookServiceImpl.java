package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.BookDao;
import com.codegnan.dao.BookDaoImpl;
import com.codegnan.exceptions.BookNotFoundException;
import com.codegnan.model.Book;

public class BookServiceImpl implements BookService {

    BookDao dao = new BookDaoImpl();

    @Override
    public void addBook(Book book) {
        dao.save(book);
    }

    @Override
    public List<Book> getAllBooks() {
        return dao.findAll();
    }

    @Override
    public Book getBookById(int id) throws BookNotFoundException {
        return dao.findById(id);
    }

    @Override
    public Book updateBook(Book book) throws BookNotFoundException {
        return dao.update(book);
    }

    @Override
    public void deleteBook(int id) throws BookNotFoundException {
        dao.deleteById(id);
    }
}


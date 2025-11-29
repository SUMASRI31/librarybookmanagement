package com.codegnan.dao;

import java.util.ArrayList;
import java.util.List;

import com.codegnan.exceptions.BookNotFoundException;
import com.codegnan.model.Book;

public class BookDaoImpl implements BookDao {

    List<Book> bookList = new ArrayList<>();

    // CREATE
    @Override
    public void save(Book book) {
        bookList.add(book);
    }

    // READ ALL
    @Override
    public List<Book> findAll() {
        return bookList;
    }

    // READ BY ID
    @Override
    public Book findById(int id) throws BookNotFoundException {
        for (Book b : bookList) {
            if (b.getId() == id) {
                return b;
            }
        }
        throw new BookNotFoundException("Book with ID " + id + " not found");
    }

    // UPDATE
    @Override
    public Book update(Book book) throws BookNotFoundException {
        for (int i = 0; i < bookList.size(); i++) {
            if (bookList.get(i).getId() == book.getId()) {
                bookList.set(i, book);
                return book;
            }
        }
        throw new BookNotFoundException("Book with ID " + book.getId() + " not found. Cannot update.");
    }

    // DELETE
    @Override
    public void deleteById(int id) throws BookNotFoundException {
        boolean found = false;
        for (int i = 0; i < bookList.size(); i++) {
            if (bookList.get(i).getId() == id) {
                bookList.remove(i);
                found = true;
                break;
            }
        }

        if (!found) {
            throw new BookNotFoundException("Book with ID " + id + " not found. Cannot delete.");
        }
    }
}


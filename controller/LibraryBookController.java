package com.codegnan.controller;

import java.util.List;

import com.codegnan.exceptions.BookNotFoundException;
import com.codegnan.model.Book;
import com.codegnan.service.BookService;
import com.codegnan.service.BookServiceImpl;

public class LibraryBookController {

    public static void main(String[] args) {

        BookService service = new BookServiceImpl();

        // Add Books
        service.addBook(new Book(101, "Java Programming", "James Gosling", 550));
        service.addBook(new Book(102, "Python Basics", "Guido van Rossum", 450));
        service.addBook(new Book(103, "Data Structures", "Mark Allen", 600));
        service.addBook(new Book(104, "Machine Learning", "Tom Mitchell", 750));
        service.addBook(new Book(105, "Database Systems", "Raghu Ramakrishnan", 500));

        System.out.println("Books added successfully");

        // Display All Books
        System.out.println("All Books");
        System.out.println("--------------------------------");
        List<Book> books = service.getAllBooks();
        for (Book b : books) {
            System.out.println(b);
        }

        // Fetch Book by ID
        System.out.println("Fetching Book With ID: 102");
        try {
            Book fetchedBook = service.getBookById(102);
            System.out.println(fetchedBook);
        } catch (BookNotFoundException e) {
            e.printStackTrace();
        }

        // Update Book with ID 103
        System.out.println("Updating Book with ID: 103");
        try {
            Book updatedBook = service.updateBook(
                    new Book(103, "Advanced Data Structures", "Mark Allen Weiss", 680));
            System.out.println("Updated Book: " + updatedBook);
        } catch (BookNotFoundException e) {
            e.printStackTrace();
        }

        // Delete Book with ID 101
        System.out.println("Deleting Book with ID: 101");
        try {
            service.deleteBook(101);
            System.out.println("Book deleted successfully");
        } catch (BookNotFoundException e) {
            e.printStackTrace();
        }

        // Final book list after modifications
        System.out.println("After All Modifications - Book List");
        System.out.println("--------------------------------------");
        List<Book> finalBooks = service.getAllBooks();
        for (Book b : finalBooks) {
            System.out.println(b);
        }
    }
}


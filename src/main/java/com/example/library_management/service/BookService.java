package com.example.library_management.service;

import java.util.List;
import java.util.Optional;

import com.example.library_management.entity.Book;
import com.example.library_management.input.BookInput;

public interface BookService {

    public List<Book> getAllBooks();

    public Optional<Book> getBookById(String id);

    public Book createBook(BookInput bookInput);

    public Book updateBook(String id, BookInput bookInput);

    public boolean deleteBook(String id);

}

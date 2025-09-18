package com.example.library_management.serviceImpl;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.library_management.dto.AuthorDTO;
import com.example.library_management.entity.Author;
import com.example.library_management.entity.Book;
import com.example.library_management.input.BookInput;
import com.example.library_management.repository.AuthorRepository;
import com.example.library_management.repository.BookRepository;
import com.example.library_management.service.BookService;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    BookRepository bookRepository;

    @Autowired
    AuthorRepository authorRepository;

    @Autowired
    ModelMapper modelMapper;

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(String id) {
        Optional<Book> bookFromDB = bookRepository.findById(id);
        return bookFromDB;
    }

    public Book createBook(BookInput bookInput) {
        Book book = modelMapper.map(bookInput, Book.class);

        book.setCreatedAt(new Date());
        book.setUpdatedAt(new Date());
        book.setDeleted(false);

        Author author = authorRepository.findById(bookInput.getAuthorId()).orElse(null);
        book.setAuthor(modelMapper.map(author, AuthorDTO.class));

        Book newBook = bookRepository.save(book);
        return newBook;

    }

    public Book updateBook(String id, BookInput bookInput) {
        Optional<Book> bookFromDB = bookRepository.findById(id);

        if (bookFromDB.isPresent()) {
            Book book = bookFromDB.get();
            if (bookInput.getTitle() != null) {
                book.setTitle(bookInput.getTitle());
            }
            if (bookInput.getGenre() != null) {
                book.setGenre(bookInput.getGenre());
            }
            if (bookInput.getPublishedYear() != null) {
                book.setPublishedYear(bookInput.getPublishedYear());
            }

            Book updatedBook = bookRepository.save(book);
            return updatedBook;

        }

        return null;

    }

    public boolean deleteBook(String id) {
        Book bookFromDB = bookRepository.findById(id).orElse(null);
        if (bookFromDB != null) {
            bookFromDB.setDeleted(true);
            bookRepository.save(bookFromDB);
            return true;
        }
        return false;
    }

}

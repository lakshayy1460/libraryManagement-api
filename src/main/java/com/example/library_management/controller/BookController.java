package com.example.library_management.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.library_management.entity.ApiResponse;
import com.example.library_management.entity.Book;
import com.example.library_management.input.BookInput;
import com.example.library_management.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    BookService bookService;

    @GetMapping("")
    public ResponseEntity<ApiResponse<List<Book>>> getAllBooks() {
        return ApiResponse.buildResponse(bookService.getAllBooks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Optional<Book>>> getBookById(@PathVariable String id) {
        return ApiResponse.buildResponse(bookService.getBookById(id), "Book found", HttpStatus.OK);
    }

    @PostMapping("")
    public ResponseEntity<ApiResponse<Book>> createBook(@RequestBody BookInput bookInput) {
        return ApiResponse.buildResponse(bookService.createBook(bookInput), "Book created successfully",
                HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Book>> updateBook(@PathVariable String id,
            @RequestBody BookInput bookInput) {
        return ApiResponse.buildResponse(bookService.updateBook(id, bookInput), "Book updated", HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public boolean deleteBook(@PathVariable String id) {
        return bookService.deleteBook(id);
    }

}

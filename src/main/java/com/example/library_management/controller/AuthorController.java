package com.example.library_management.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.library_management.entity.Author;
import com.example.library_management.input.AuthorInput;
import com.example.library_management.service.AuthorService;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    @Autowired
    AuthorService authorService;

    @GetMapping("")
    public List<Author> getAllAuthors() {
        return authorService.getAllAuthors();
    }

    @GetMapping("/{id}")
    public Optional<Author> getAuthorById(@PathVariable String id) {
        return authorService.getAuthorById(id);
    }

    @PostMapping("")
    public Author createAuthor(@RequestBody AuthorInput authorInput) {
        return authorService.createAuthor(authorInput);
    }

    @PutMapping("/{id}")
    public Author updateAuthor(@PathVariable String id, @RequestBody AuthorInput authorInput) {
        return authorService.updateAuthor(id, authorInput);
    }

    @DeleteMapping("/{id}")
    public boolean deleteAuthor(@PathVariable String id) {
        return authorService.deleteAuthor(id);
    }

}

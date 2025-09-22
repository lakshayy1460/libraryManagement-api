package com.example.library_management.service;

import java.util.List;
import java.util.Optional;

import com.example.library_management.entity.Author;
import com.example.library_management.input.AuthorInput;

public interface AuthorService {

    public List<Author> getAllAuthors(int page, int limit, String sortBy, int sortDirection);

    public Optional<Author> getAuthorById(String id);

    public Author createAuthor(AuthorInput authorInput);

    public Author updateAuthor(String id, AuthorInput authorInput);

    public boolean deleteAuthor(String id);

}

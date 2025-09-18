package com.example.library_management.serviceImpl;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.library_management.entity.Author;
import com.example.library_management.input.AuthorInput;
import com.example.library_management.repository.AuthorRepository;
import com.example.library_management.service.AuthorService;

@Service
public class AuthorServiceImpl implements AuthorService {

    @Autowired
    AuthorRepository authorRepository;

    @Autowired
    ModelMapper modelMapper;

    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    public Optional<Author> getAuthorById(String id) {
        Optional<Author> authorFromDB = authorRepository.findById(id);
        return authorFromDB;
    }

    public Author createAuthor(AuthorInput authorInput) {
        Author author = modelMapper.map(authorInput, Author.class);

        author.setDeleted(false);
        author.setCreatedAt(new Date());
        author.setUpdatedAt(new Date());

        Author newAuthor = authorRepository.save(author);
        return newAuthor;
    }

    public Author updateAuthor(String id, AuthorInput authorInput) {

        Optional<Author> authFromDB = authorRepository.findById(id);

        if (authFromDB.isPresent()) {
            Author author = authFromDB.get();

            if (authorInput.getName() != null) {
                author.setName(authorInput.getName());
            }
            if (authorInput.getDob() != null) {
                author.setDob(authorInput.getDob());
            }
            if (authorInput.getNationality() != null) {
                author.setNationality(authorInput.getNationality());
            }

            Author updatedAuthor = authorRepository.save(author);

            updatedAuthor.setUpdatedAt(new Date());

            return updatedAuthor;
        }
        return null;
    }

    public boolean deleteAuthor(String id) {
        Author authorFromDB = authorRepository.findById(id).orElse(null);
        if (authorFromDB != null) {
            authorFromDB.setDeleted(true);
            authorRepository.save(authorFromDB);
            return true;
        }
        return false;
    }

}

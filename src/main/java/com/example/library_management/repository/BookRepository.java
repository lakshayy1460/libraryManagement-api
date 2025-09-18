package com.example.library_management.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.library_management.entity.Book;

@Repository
public interface BookRepository extends MongoRepository<Book, String> {

}

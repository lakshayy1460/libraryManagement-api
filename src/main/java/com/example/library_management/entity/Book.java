package com.example.library_management.entity;

import java.util.Date;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.example.library_management.dto.AuthorDTO;

import lombok.Data;

@Data
@Document("books")
public class Book {

    @Id
    private String id;

    private AuthorDTO author;

    private String title;

    private String genre;

    private Date publishedYear;

    private Date createdAt;

    private Date updatedAt;

    private boolean isDeleted;

}

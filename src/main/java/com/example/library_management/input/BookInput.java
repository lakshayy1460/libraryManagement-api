package com.example.library_management.input;

import java.util.Date;

import lombok.Data;

@Data
public class BookInput {

    private String authorId;

    private String title;

    private String genre;

    private Date publishedYear;

}

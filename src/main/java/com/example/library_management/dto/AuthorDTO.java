package com.example.library_management.dto;

import java.util.Date;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Document(collection = "authors")
@NoArgsConstructor
@AllArgsConstructor
public class AuthorDTO {

    @Id
    private String id;

    private String name;

    private Date dob;

    private String nationality;

    private boolean isDeleted;

}

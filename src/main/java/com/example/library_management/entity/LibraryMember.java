package com.example.library_management.entity;

import java.util.Date;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document("libraryMembers")
public class LibraryMember {

    @Id
    private String id;

    private String fullName;

    private Date membershipDate;

    private Address address;

    private List<String> borrowedBooksId;

    private Date createdAt;

    private Date updatedAt;

    private boolean isDeleted;

}

package com.example.library_management.input;

import java.util.Date;
import java.util.List;

import com.example.library_management.entity.Address;

import lombok.Data;

@Data
public class LibraryMemberInput {

    private String fullName;

    private Date membershipDate;

    private Address address;

    private List<String> borrowedBooksId;

}

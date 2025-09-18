package com.example.library_management.input;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthorInput {

    private String name;

    private Date dob;

    private String nationality;

}

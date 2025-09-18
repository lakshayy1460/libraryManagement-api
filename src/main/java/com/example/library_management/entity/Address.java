package com.example.library_management.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Address {

    private int pincode;

    private String locality;

    private String state;
}

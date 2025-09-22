package com.example.library_management.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.library_management.entity.ApiResponse;
import com.example.library_management.entity.LibraryMember;
import com.example.library_management.input.LibraryMemberInput;
import com.example.library_management.service.LibraryMemberService;

@RestController
@RequestMapping("/api/libraryMembers")
public class LibraryMemberController {

    @Autowired
    LibraryMemberService libraryMemberService;

    @GetMapping("")
    public ResponseEntity<ApiResponse<List<LibraryMember>>> getAllLibraryMembers() {
        return ApiResponse.buildResponse(libraryMemberService.getAllLibraryMembers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Optional<LibraryMember>>> getLibraryMemberById(@PathVariable String id) {
        return ApiResponse.buildResponse(libraryMemberService.getLibraryMemberById(id), "Library Member found",
                HttpStatus.OK);
    }

    @PostMapping("")
    public ResponseEntity<ApiResponse<LibraryMember>> createLibraryMember(
            @RequestBody LibraryMemberInput libraryMemberInput) {
        return ApiResponse.buildResponse(libraryMemberService.createLibraryMember(libraryMemberInput),
                "Library Member created successfully",
                HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<LibraryMember>> updateLibraryMember(@PathVariable String id,
            @RequestBody LibraryMemberInput libraryMemberInput) {
        return ApiResponse.buildResponse(libraryMemberService.updateLibraryMember(id, libraryMemberInput),
                "Library Member updated",
                HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public boolean deleteLibraryMember(@PathVariable String id) {
        return libraryMemberService.deleteLibraryMember(id);
    }

}

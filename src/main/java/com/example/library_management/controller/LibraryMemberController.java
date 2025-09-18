package com.example.library_management.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.library_management.entity.LibraryMember;
import com.example.library_management.input.LibraryMemberInput;
import com.example.library_management.service.LibraryMemberService;

@RestController
@RequestMapping("/api/libraryMembers")
public class LibraryMemberController {

    @Autowired
    LibraryMemberService libraryMemberService;

    @GetMapping("")
    public List<LibraryMember> getAllLibraryMembers() {
        return libraryMemberService.getAllLibraryMembers();
    }

    @GetMapping("/{id}")
    public Optional<LibraryMember> getLibraryMemberById(@PathVariable String id) {
        return libraryMemberService.getLibraryMemberById(id);
    }

    @PostMapping("")
    public LibraryMember createLibraryMember(@RequestBody LibraryMemberInput memberInput) {
        return libraryMemberService.createLibraryMember(memberInput);
    }

}

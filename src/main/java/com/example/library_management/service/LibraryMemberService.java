package com.example.library_management.service;

import java.util.List;
import java.util.Optional;

import com.example.library_management.entity.LibraryMember;
import com.example.library_management.input.LibraryMemberInput;

public interface LibraryMemberService {

    public List<LibraryMember> getAllLibraryMembers();

    public Optional<LibraryMember> getLibraryMemberById(String id);

    public LibraryMember createLibraryMember(LibraryMemberInput memberInput);

    public LibraryMember updateLibraryMember(String id, LibraryMemberInput memberInput);

    public boolean deleteLibraryMember(String id);

}

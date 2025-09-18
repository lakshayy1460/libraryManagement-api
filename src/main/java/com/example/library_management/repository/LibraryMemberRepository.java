package com.example.library_management.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.library_management.entity.LibraryMember;

@Repository
public interface LibraryMemberRepository extends MongoRepository<LibraryMember, String> {

}

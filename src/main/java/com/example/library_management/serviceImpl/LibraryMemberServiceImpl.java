package com.example.library_management.serviceImpl;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.library_management.entity.LibraryMember;
import com.example.library_management.input.LibraryMemberInput;
import com.example.library_management.repository.LibraryMemberRepository;
import com.example.library_management.service.LibraryMemberService;

@Service
public class LibraryMemberServiceImpl implements LibraryMemberService {

    @Autowired
    LibraryMemberRepository libraryMemberRepository;

    @Autowired
    ModelMapper modelMapper;

    public List<LibraryMember> getAllLibraryMembers() {
        return libraryMemberRepository.findAll();
    }

    public Optional<LibraryMember> getLibraryMemberById(String id) {
        Optional<LibraryMember> memberFromDB = libraryMemberRepository.findById(id);
        return memberFromDB;
    }

    public LibraryMember createLibraryMember(LibraryMemberInput memberInput) {
        LibraryMember member = modelMapper.map(memberInput, LibraryMember.class);

        member.setId(null);

        member.setCreatedAt(new Date());
        member.setUpdatedAt(new Date());
        member.setDeleted(false);

        LibraryMember newMember = libraryMemberRepository.save(member);
        return newMember;
    }

    public LibraryMember updateLibraryMember(String id, LibraryMemberInput memberInput) {

        Optional<LibraryMember> memberFromDB = libraryMemberRepository.findById(id);

        if (memberFromDB.isPresent()) {
            LibraryMember member = memberFromDB.get();

            if (memberInput.getFullName() != null) {
                member.setFullName(memberInput.getFullName());
            }
            if (memberInput.getMembershipDate() != null) {
                member.setMembershipDate(memberInput.getMembershipDate());
            }
            if (memberInput.getAddress() != null) {
                member.setAddress(memberInput.getAddress());
            }
            if (memberInput.getBorrowedBooksId() != null) {
                member.setBorrowedBooksId(memberInput.getBorrowedBooksId());
            }

            LibraryMember updatedMember = libraryMemberRepository.save(member);
            return updatedMember;

        }

        return null;
    }

    public boolean deleteLibraryMember(String id) {
        LibraryMember memberFromDB = libraryMemberRepository.findById(id).orElse(null);

        if (memberFromDB != null) {
            memberFromDB.setDeleted(true);
            libraryMemberRepository.save(memberFromDB);
            return true;
        }

        return false;
    }

}

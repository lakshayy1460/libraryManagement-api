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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.library_management.entity.ApiResponse;
import com.example.library_management.entity.Author;
import com.example.library_management.input.AuthorInput;
import com.example.library_management.service.AuthorService;
import com.example.library_management.utils.ErrorMessageConstants;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    @Autowired
    AuthorService authorService;

    @GetMapping("")
    public ResponseEntity<ApiResponse<List<Author>>> getAllAuthors(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "", required = false) String sortBy,
            @RequestParam(defaultValue = "1") int sortDirection) {

        if (limit < 0) {
            return ApiResponse.buildError(ErrorMessageConstants.INVALID_LIMIT, HttpStatus.BAD_REQUEST);
        }

        List<String> validSortFields = List.of("name");
        if (sortBy != null && !sortBy.isEmpty() && !validSortFields.contains(sortBy)) {
            return ApiResponse.buildError("Invalid Sort Field.", HttpStatus.BAD_REQUEST);
        }

        if (sortDirection != 1 && sortDirection != -1) {
            return ApiResponse.buildError(ErrorMessageConstants.INVALID_SORT_DIRECTION, HttpStatus.BAD_REQUEST);
        }

        return ApiResponse.buildResponse(authorService.getAllAuthors(page, limit, sortBy, sortDirection));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Optional<Author>>> getAuthorById(@PathVariable String id) {
        return ApiResponse.buildResponse(authorService.getAuthorById(id), "Author found", HttpStatus.OK);
    }

    @PostMapping("")
    public ResponseEntity<ApiResponse<Author>> createAuthor(@RequestBody AuthorInput authorInput) {
        return ApiResponse.buildResponse(authorService.createAuthor(authorInput), "Author created successfully",
                HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Author>> updateAuthor(@PathVariable String id,
            @RequestBody AuthorInput authorInput) {
        return ApiResponse.buildResponse(authorService.updateAuthor(id, authorInput), "Author updated", HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public boolean deleteAuthor(@PathVariable String id) {
        return authorService.deleteAuthor(id);
    }

}

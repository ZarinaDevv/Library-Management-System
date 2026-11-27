package org.example.library.controller;

import lombok.RequiredArgsConstructor;
import org.example.library.dto.request.AuthorRequestDto;
import org.example.library.dto.response.AuthorResponseDto;
import org.example.library.model.Author;
import org.example.library.repository.AuthorRepository;
import org.example.library.service.AuthorService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/authors")
@RequiredArgsConstructor
public class AuthorController {
    private final AuthorService authorService;

    @GetMapping
    public List<AuthorResponseDto> getAllAuthors() {
        return authorService.getAllAuthors();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AuthorResponseDto createAuthor(@RequestBody AuthorRequestDto requestDto) {
        return authorService.createAuthor(requestDto);
    }
}

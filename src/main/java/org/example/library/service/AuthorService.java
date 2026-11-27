package org.example.library.service;

import org.example.library.dto.request.AuthorRequestDto;
import org.example.library.dto.response.AuthorResponseDto;

import java.util.List;

public interface AuthorService {
    AuthorResponseDto createAuthor(AuthorRequestDto request);

    List<AuthorResponseDto> getAllAuthors();
}

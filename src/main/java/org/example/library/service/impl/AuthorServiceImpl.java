package org.example.library.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.library.dto.request.AuthorRequestDto;
import org.example.library.dto.response.AuthorResponseDto;
import org.example.library.model.Author;
import org.example.library.repository.AuthorRepository;
import org.example.library.service.AuthorService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepository authorRepository;
    @Override
    public AuthorResponseDto createAuthor(AuthorRequestDto request) {
        Author author = new Author();
        author.setName(request.getName());
        author.setCountry(request.getCountry());

        authorRepository.save(author);
        return authorResponseDto(author);
    }

    @Override
    public List<AuthorResponseDto> getAllAuthors() {
        List<Author> authors = authorRepository.findAll();

        List<AuthorResponseDto> responses = new ArrayList<>();

        for (Author author : authors) {
            AuthorResponseDto dto = authorResponseDto(author);
            responses.add(dto);
        }

        return responses;
    }

    private static AuthorResponseDto authorResponseDto(Author author){
        return AuthorResponseDto.builder()
                .id(author.getId())
                .name(author.getName())
                .country(author.getCountry())
                .build();
    }
}

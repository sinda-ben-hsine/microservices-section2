package com.sinda.genre.service;

import com.sinda.genre.dto.GenreDto;
import com.sinda.genre.entites.Genre;
import com.sinda.genre.repos.GenreRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
@AllArgsConstructor
@Service


public class GenreServiceImpl implements GenreService{
    private GenreRepository genreRepository;
    @Override
    public GenreDto getGenreById(Long id) {
        Genre genre = genreRepository.findById(id).get();
        return new GenreDto(
                genre.getId(),
                genre.getGenreName(),
                genre.getDescription()
        );

    }}

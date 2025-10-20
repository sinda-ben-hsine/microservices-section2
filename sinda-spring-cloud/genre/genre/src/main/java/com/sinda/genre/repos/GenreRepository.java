package com.sinda.genre.repos;

import com.sinda.genre.entites.Genre;
import org.springframework.data.jpa.repository.JpaRepository;


public interface GenreRepository extends JpaRepository<Genre, Long> {
}

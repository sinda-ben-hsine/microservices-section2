package com.sinda.genre;

import com.sinda.genre.entites.Genre;
import com.sinda.genre.repos.GenreRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GenreApplication {

	public static void main(String[] args) {
		SpringApplication.run(GenreApplication.class, args);
	}

    @Bean
    CommandLineRunner commandLineRunner(GenreRepository genreRepository) {
        return args -> {
            genreRepository.save(Genre.builder()
                    .GenreName("Romantique")
                    .Description("ce genre est pour une catégorie spécial  ")
                    .build());

        };
    }


}

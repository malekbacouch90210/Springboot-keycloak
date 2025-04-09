package com.malek.mangas;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import com.malek.mangas.entities.Manga;

@SpringBootApplication
public class MangasApplication implements CommandLineRunner {

    @Autowired
    private RepositoryRestConfiguration repositoryRestConfiguration;

    public static void main(String[] args) {
        SpringApplication.run(MangasApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Expose les ids des entités Manga pour les réponses API
        repositoryRestConfiguration.exposeIdsFor(Manga.class);
    }
}

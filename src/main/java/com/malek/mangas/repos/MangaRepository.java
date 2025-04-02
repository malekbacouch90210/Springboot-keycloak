package com.malek.mangas.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.malek.mangas.entities.Manga;

public interface MangaRepository extends JpaRepository<Manga, Long> {
}
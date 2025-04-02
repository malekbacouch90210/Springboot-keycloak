package com.malek.mangas.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.malek.mangas.entities.Manga;

public interface MangaService {
	Manga saveManga(Manga m);

	Manga updateManga(Manga m);

	void deleteManga(Manga m);

	void deleteMangaById(Long id);

	Manga getManga(Long id);

	List<Manga> getAllMangas();
	
	Page<Manga> getAllMangasParPage(int page, int size) {
		
	}
}
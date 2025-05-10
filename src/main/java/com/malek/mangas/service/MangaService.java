package com.malek.mangas.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.malek.mangas.dto.MangaDTO;
import com.malek.mangas.entities.Demographie;
import com.malek.mangas.entities.Manga;

public interface MangaService {
	MangaDTO saveManga(MangaDTO m);
	
	MangaDTO getManga(Long id);

	List<MangaDTO> getAllMangas();

	MangaDTO updateManga(MangaDTO m);

	void deleteManga(Manga m);

	void deleteMangaById(Long id);

	
	
	Page<Manga> getAllMangasParPage(int page, int size);
	
	List<Manga> findByNomManga(String nom);
	
    List<Manga> findByNomMangaContains(String nom);
    
    List<Manga> findByNomPrix(String nom, Double prix);
    
    List<Manga> findByDemographie(Demographie demographie);
    
    List<Manga> findByDemographieIdDem(Long id);
    
    List<Manga> findByOrderByNomMangaAsc();
    
    List<Manga> trierMangasNomsPrix();
    
    List<Demographie> getAllDemographies();
    
    MangaDTO convertEntityToDto(Manga manga);
    
    Manga convertDtoToEntity(MangaDTO mangaDto);



	
}
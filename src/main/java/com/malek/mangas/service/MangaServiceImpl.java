package com.malek.mangas.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.malek.mangas.entities.Demographie;
import com.malek.mangas.entities.Manga;
import com.malek.mangas.repos.DemographieRepository;
import com.malek.mangas.repos.MangaRepository;

@Service
public class MangaServiceImpl implements MangaService {
	@Autowired
	MangaRepository mangaRepository;
	
	@Autowired
	DemographieRepository demographieRepository;

	@Override
	public Manga saveManga(Manga m) {
		return mangaRepository.save(m);
	}

	@Override
	public Manga updateManga(Manga m) {
		return mangaRepository.save(m);
	}

	@Override
	public void deleteManga(Manga m) {
		mangaRepository.delete(m);
	}

	@Override
	public void deleteMangaById(Long id) {
		mangaRepository.deleteById(id);
	}

	@Override
	public Manga getManga(Long id) {
		return mangaRepository.findById(id).get();
	}

	@Override
	public List<Manga> getAllMangas() {
		return mangaRepository.findAll();
	}

	@Override
	public Page<Manga> getAllMangasParPage(int page, int size) {
		return mangaRepository.findAll(PageRequest.of(page, size));
	}
	
	@Override
	public List<Manga> findByNomManga(String nom) {
	    return mangaRepository.findByNomManga(nom);
	}

	@Override
	public List<Manga> findByNomMangaContains(String nom) {
	    return mangaRepository.findByNomMangaContains(nom);
	}

	@Override
	public List<Manga> findByNomPrix(String nom, Double prix) {
	    return mangaRepository.findByNomPrix(nom, prix);
	}

	@Override
	public List<Manga> findByDemographie(Demographie demographie) {
	    return mangaRepository.findByDemographie(demographie);
	}

	@Override
	public List<Manga> findByDemographieIdDem(Long id) {
	    return mangaRepository.findByDemographieIdDem(id);
	}

	@Override
	public List<Manga> findByOrderByNomMangaAsc() {
	    return mangaRepository.findByOrderByNomMangaAsc();
	}

	@Override
	public List<Manga> trierMangasNomsPrix() {
	    return mangaRepository.trierMangasNomsPrix();
	}
	
	

	@Override
	public List<Demographie> getAllDemographies() {
	    return demographieRepository.findAll();
	}



	
	
}

package com.malek.mangas.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.malek.mangas.entities.Manga;
import com.malek.mangas.repos.MangaRepository;

@Service
public class MangaServiceImpl implements MangaService {
	@Autowired
	MangaRepository mangaRepository;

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
	
	
}

package com.malek.mangas;

import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;

import com.malek.mangas.entities.Manga;
import com.malek.mangas.repos.MangaRepository;
import com.malek.mangas.service.MangaService;

@SpringBootTest
class MangasApplicationTests {
	@Autowired
	private MangaRepository mangaRepository;
	 
	@Autowired
	private MangaService mangaService;
	

	@Test
	public void testCreateManga() {
		Manga manga = new Manga("Attack on titan", 11.99, new Date());
		mangaRepository.save(manga);
	}

	@Test
	public void testFindManga() {
		Manga m = mangaRepository.findById(1L).get();
		System.out.println(m);
	}

	@Test
	public void testUpdateManga() {
		Manga m = mangaRepository.findById(1L).get();
		m.setPrixManga(10.0);
		mangaRepository.save(m);
	}

	@Test
	public void testDeleteManga() {
		mangaRepository.deleteById(1L);
	}

	@Test
	public void testListerTousMangas() {
		List<Manga> mangas = mangaRepository.findAll();
		for (Manga m : mangas) {
			System.out.println(m);
		}
	}
	
	@Test
	public void testFindByNomMangaContains() {
	    Page<Manga> mangas = MangaService.getAllMangasParPage(0, 2);
	    System.out.println(mangas.getSize());
	    System.out.println(mangas.getTotalElements());
	    System.out.println(mangas.getTotalPages());
	    mangas.getContent().forEach(m -> {System.out.println(m.toString()); });
	    /*ou bien
	    for (Manga m : mangas)
	    {
	        System.out.println(m);
	    } */
	}

}


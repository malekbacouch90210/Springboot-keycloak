package com.malek.mangas;

import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;

import com.malek.mangas.entities.Demographie;
import com.malek.mangas.entities.Manga;
import com.malek.mangas.repos.MangaRepository;
import com.malek.mangas.service.MangaService;


@SpringBootTest
class MangasApplicationTests {
	@Autowired
	private MangaRepository mangaRepository;
	 
	
	
	

	@Test
	public void testCreateManga() {
		Manga manga = new Manga("HunterXhunter", 9.75, new Date());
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
	public void testFindByNomManga() {
	    List<Manga> mangas = mangaRepository.findByNomManga("One Piece");
	    for (Manga m : mangas) {
	        System.out.println(m);
	    }
	}
	@Test
	public void testFindByNomMangaContains() {
	    List<Manga> mangas = mangaRepository.findByNomMangaContains("t");
	    for (Manga m : mangas) {
	        System.out.println(m);
	    }
	}
	@Test
	public void testFindByNomPrix() {
	    List<Manga> mangas = mangaRepository.findByNomPrix("Attack on titan", 9.0);
	    for (Manga m : mangas) {
	        System.out.println(m);
	    }
	}
	
	@Test
	public void testFindByDemographie() {
	    Demographie demo = new Demographie();
	    /*demo.setIdDem(1L);*/
	    List<Manga> mangas = mangaRepository.findByDemographie(demo);
	    for (Manga m : mangas) {
	        System.out.println(m);
	    }
	}
	
	@Test
	public void findByDemographieIdDem() {
	    List<Manga> mangas = mangaRepository.findByDemographieIdDem(2L);
	    for (Manga m : mangas) {
	        System.out.println(m);
	    }
	}
	
	@Test
	public void testFindByOrderByNomMangaAsc() {
	    List<Manga> mangas = mangaRepository.findByOrderByNomMangaAsc();
	    for (Manga m : mangas) {
	        System.out.println(m);
	    }
	}
	
	@Test
	public void testTrierMangasNomsPrix() {
	    List<Manga> mangas = mangaRepository.trierMangasNomsPrix();
	    for (Manga m : mangas) {
	        System.out.println(m);
	    }
	}








	
	

}


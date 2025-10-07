package com.malek.mangas.restcontrollers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.malek.mangas.entities.Manga;
import com.malek.mangas.service.MangaService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class MangaRESTController {

	@Autowired
	MangaService mangaService;

	@RequestMapping(path = "all", method = RequestMethod.GET)
	public List<Manga> getAllMangas() {
		return mangaService.getAllMangas();
	}

	@RequestMapping(value = "/getbyid/{id}", method = RequestMethod.GET)
	public Manga getMangaById(@PathVariable("id") Long id) {
		return mangaService.getManga(id);
	}

	@RequestMapping(value = "/addman", method = RequestMethod.POST)
	public Manga createManga(@RequestBody Manga manga) {
		return mangaService.saveManga(manga);
	}

	@RequestMapping(value = "/updateman", method = RequestMethod.PUT)
	public Manga updateManga(@RequestBody Manga manga) {
		return mangaService.updateManga(manga);
	}

	@RequestMapping(value = "/delman/{id}", method = RequestMethod.DELETE)
	public void deleteManga(@PathVariable("id") Long id) {
		mangaService.deleteMangaById(id);
	}

	@RequestMapping(value = "/mansDem/{idDem}", method = RequestMethod.GET)
	public List<Manga> getMangasByDemId(@PathVariable("idDem") Long idDem) {
		return mangaService.findByDemographieIdDem(idDem);
	}

	@RequestMapping(value = "/mansByName/{nom}", method = RequestMethod.GET)
	public List<Manga> findByNomProduitContains(@PathVariable("nom") String nom) {
		return mangaService.findByNomMangaContains(nom);
	}

	@GetMapping("/auth")
	Authentication getAuth(Authentication auth) {
		return auth;
	}

}
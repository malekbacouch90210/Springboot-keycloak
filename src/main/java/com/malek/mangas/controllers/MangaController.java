package com.malek.mangas.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.malek.mangas.dto.MangaDTO;
import com.malek.mangas.entities.Demographie;
import com.malek.mangas.entities.Manga;
import com.malek.mangas.repos.DemographieRepository;
import com.malek.mangas.service.MangaService;
import jakarta.validation.Valid;

@Controller
public class MangaController {

	@Autowired
	MangaService mangaService;

	@Autowired
	DemographieRepository demographieRepository; // Ajout pour récupérer Demographie

	@RequestMapping("/MyView")
	public String myView() {
		return "MyView";
	}

	@RequestMapping("/")
	public String welcome() {
		return "index";
	}

	@RequestMapping("/listeMangas")
	public String listeMangas(ModelMap modelMap, @RequestParam(name = "page", defaultValue = "0") int page,
			@RequestParam(name = "size", defaultValue = "2") int size) {
		Page<Manga> mangas = mangaService.getAllMangasParPage(page, size);
		modelMap.addAttribute("mangas", mangas);
		modelMap.addAttribute("pages", new int[mangas.getTotalPages()]);
		modelMap.addAttribute("currentPage", page);
		modelMap.addAttribute("size", size);
		return "listeMangas";
	}

	@RequestMapping("/showCreate")
	public String showCreate(ModelMap modelMap) {
		modelMap.addAttribute("manga", new MangaDTO());
		modelMap.addAttribute("mode", "new");
		modelMap.addAttribute("demographies", mangaService.getAllDemographies());
		return "formManga";
	}

	@RequestMapping("/saveManga")
	public String saveManga(@Valid @ModelAttribute("manga") MangaDTO manga, BindingResult bindingResult,
			ModelMap modelMap, @RequestParam(name = "page", defaultValue = "0") int page,
			@RequestParam(name = "size", defaultValue = "2") int size,
			@RequestParam(name = "demographie") Long demographieId) {
		if (bindingResult.hasErrors()) {
			modelMap.addAttribute("mode", manga.getIdManga() == null ? "new" : "edit");
			modelMap.addAttribute("demographies", mangaService.getAllDemographies());
			return "formManga";
		}

		// Récupérer l'objet Demographie à partir de l'ID
		Demographie demographie = demographieRepository.findById(demographieId).orElse(null);
		manga.setDemographie(demographie);

		boolean isNew = manga.getIdManga() == null;
		mangaService.saveManga(manga);

		int currentPage = isNew ? mangaService.getAllMangasParPage(page, size).getTotalPages() - 1 : page;
		return "redirect:/listeMangas?page=" + currentPage + "&size=" + size;
	}

	@RequestMapping("/supprimerManga")
	public String supprimerManga(@RequestParam("id") Long id, ModelMap modelMap,
			@RequestParam(name = "page", defaultValue = "0") int page,
			@RequestParam(name = "size", defaultValue = "2") int size) {
		mangaService.deleteMangaById(id);
		Page<Manga> mangas = mangaService.getAllMangasParPage(page, size);
		modelMap.addAttribute("mangas", mangas);
		modelMap.addAttribute("pages", new int[mangas.getTotalPages()]);
		modelMap.addAttribute("currentPage", page);
		modelMap.addAttribute("size", size);
		return "listeMangas";
	}

	@RequestMapping("/modifierManga")
	public String editerManga(@RequestParam("id") Long id, ModelMap modelMap,
			@RequestParam(name = "page", defaultValue = "0") int page,
			@RequestParam(name = "size", defaultValue = "2") int size) {
		MangaDTO manga = mangaService.getManga(id);
		modelMap.addAttribute("manga", manga);
		modelMap.addAttribute("mode", "edit");
		modelMap.addAttribute("demographies", mangaService.getAllDemographies());
		modelMap.addAttribute("page", page);
		modelMap.addAttribute("size", size);
		return "formManga";
	}

	@RequestMapping("/updateManga")
	public String updateManga(@Valid @ModelAttribute("manga") MangaDTO manga, BindingResult bindingResult,
			ModelMap modelMap, @RequestParam(name = "page", defaultValue = "0") int page,
			@RequestParam(name = "size", defaultValue = "2") int size,
			@RequestParam(name = "demographie") Long demographieId) {
		if (bindingResult.hasErrors()) {
			modelMap.addAttribute("mode", "edit");
			modelMap.addAttribute("demographies", mangaService.getAllDemographies());
			return "formManga";
		}

		// Récupérer l'objet Demographie à partir de l'ID
		Demographie demographie = demographieRepository.findById(demographieId).orElse(null);
		manga.setDemographie(demographie);

		mangaService.updateManga(manga);
		return "redirect:/listeMangas?page=" + page + "&size=" + size;
	}
}
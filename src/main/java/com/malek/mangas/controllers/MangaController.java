package com.malek.mangas.controllers;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.malek.mangas.entities.Manga;
import com.malek.mangas.service.MangaService;

@Controller
public class MangaController {

    @Autowired
    MangaService mangaService;

	@RequestMapping("/MyView")
	public String myView() {
		return "MyView";
	}


	@RequestMapping("/listeMangas")
	public String listeMangas(ModelMap modelMap, @RequestParam(name = "page", defaultValue = "0") int page, @RequestParam(name = "size", defaultValue = "2") int size) 
	{
		Page<Manga> mangas = mangaService.getAllMangasParPage(page, size);
		modelMap.addAttribute("mangas", mangas);
		modelMap.addAttribute("pages", new int[mangas.getTotalPages()]);
		modelMap.addAttribute("currentPage", page);

		return "listeMangas";
	}


    @RequestMapping("/showCreate")
    public String showCreate(ModelMap modelMap) {
    	modelMap.addAttribute("manga", new Manga());
        return "createManga";
    }

    @RequestMapping("/saveManga")
    public String saveManga(@Validated Manga manga, BindingResult bindingResult,
			@RequestParam(name="page", defaultValue = "0") int page,
			@RequestParam(name="size", defaultValue = "2") int size) {
		int currentPage;
		boolean isNew = false;
		
		if (bindingResult.hasErrors()) return "formManga";
		
		if (manga.getIdManga() == null)
		    isNew = true;
	  			   
	  	mangaService.saveManga(manga);
	  	if (isNew) {
	  		Page<Manga> mangas = mangaService.getAllMangasParPage(page, size);
	  		currentPage = mangas.getTotalPages() - 1;
	  	} else {
	  		currentPage = page;
	  	}
		return ("redirect:/ListeMangas?page=" + currentPage + "&size=" + size);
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
			@RequestParam(name="page", defaultValue = "0") int page,
			@RequestParam(name="size", defaultValue = "2") int size) {
		Manga m = mangaService.getManga(id);  // Remplace 'produitService' par 'mangaService'
		modelMap.addAttribute("mode", "edit");
		modelMap.addAttribute("manga", m);  // Remplace 'produit' par 'manga'
		modelMap.addAttribute("page", page);
		modelMap.addAttribute("size", size);
		return "formManga";  // Remplace 'formProduit' par 'formManga'
}


    @RequestMapping("/updateManga")
    public String updateManga(@ModelAttribute("manga") Manga manga,
                              @RequestParam("date") String date,
                              ModelMap modelMap) throws ParseException {
        // Conversion de la date
        SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
        Date dateCreation = dateformat.parse(date);
        manga.setDateCreation(dateCreation);

        mangaService.updateManga(manga);
        List<Manga> mangas = mangaService.getAllMangas();
        modelMap.addAttribute("mangas", mangas);
        return "listeMangas";
    }
}

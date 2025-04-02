package com.malek.mangas.controllers;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.malek.mangas.entities.Manga;
import com.malek.mangas.service.MangaService;

@Controller
public class MangaController {

    @Autowired
    MangaService mangaService;

    @RequestMapping("/listeMangas")
    public String listeMangas(ModelMap modelMap) {
        List<Manga> mangas = mangaService.getAllMangas();
        modelMap.addAttribute("mangas", mangas);
        return "listeMangas";
    }

    @RequestMapping("/showCreate")
    public String showCreate() {
        return "createManga";
    }

    @RequestMapping("/saveManga")
    public String saveManga(@ModelAttribute("manga") Manga manga,
                            @RequestParam("date") String date,
                            ModelMap modelMap) throws ParseException {
        // Conversion de la date
        SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
        Date dateCreation = dateformat.parse(date);
        manga.setDateCreation(dateCreation);

        Manga savedManga = mangaService.saveManga(manga);
        String msg = "Manga enregistré avec Id " + savedManga.getIdManga();
        modelMap.addAttribute("msg", msg);
        return "createManga";
    }

    @RequestMapping("/supprimerManga")
    public String supprimerManga(@RequestParam("id") Long id, ModelMap modelMap) {
        mangaService.deleteMangaById(id);
        List<Manga> mangas = mangaService.getAllMangas();
        modelMap.addAttribute("mangas", mangas);
        return "listeMangas";
    }

    @RequestMapping("/modifierManga")
    public String editerManga(@RequestParam("id") Long id, ModelMap modelMap) {
        Manga m = mangaService.getManga(id);
        modelMap.addAttribute("manga", m);
        return "editerManga";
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

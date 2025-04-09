package com.malek.mangas.entities;

import org.springframework.data.rest.core.config.Projection;

@Projection(name = "nomManga", types = { Manga.class })
public interface MangaProjection {
    public String getNomManga();
}

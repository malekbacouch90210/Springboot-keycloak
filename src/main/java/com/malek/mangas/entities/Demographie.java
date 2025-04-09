package com.malek.mangas.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Demographie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDem;
    private String nomDem;
    private String descriptionDem;

    @JsonIgnore
    @OneToMany(mappedBy = "demographie")
    private List<Manga> mangas;

    public Demographie() {}

    public Demographie(String nomDem, String descriptionDem, List<Manga> mangas) {
        super();
        this.nomDem = nomDem;
        this.descriptionDem = descriptionDem;
        this.mangas = mangas;
    }

    public Long getIdDem() {
        return idDem;
    }

    public void setIdDem(Long idDem) {
        this.idDem = idDem;
    }

    public String getNomDem() {
        return nomDem;
    }

    public void setNomDem(String nomDem) {
        this.nomDem = nomDem;
    }

    public String getDescriptionDem() {
        return descriptionDem;
    }

    public void setDescriptionDem(String descriptionDem) {
        this.descriptionDem = descriptionDem;
    }

    public List<Manga> getMangas() {
        return mangas;
    }

    public void setMangas(List<Manga> mangas) {
        this.mangas = mangas;
    }
}


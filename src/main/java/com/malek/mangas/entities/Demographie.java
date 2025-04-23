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

	


    

    
}


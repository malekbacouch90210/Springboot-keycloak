package com.malek.mangas.entities;

import java.util.Date;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Manga {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idManga;
	private String nomManga;
	private Double prixManga;
	private Date dateCreation;
	@ManyToOne
	private Demographie demographie;


	public Manga() {
		super();
	}

	public Manga(String nomManga, Double prixManga, Date dateCreation) {
		super();
		this.nomManga = nomManga;
		this.prixManga = prixManga;
		this.dateCreation = dateCreation;
	}

	public Long getIdManga() {
		return idManga;
	}

	public void setIdManga(Long idManga) {
		this.idManga = idManga;
	}

	public String getNomManga() {
		return nomManga;
	}

	public void setNomManga(String nomManga) {
		this.nomManga = nomManga;
	}

	public Double getPrixManga() {
		return prixManga;
	}

	public void setPrixManga(Double prixManga) {
		this.prixManga = prixManga;
	}

	public Date getDateCreation() {
		return dateCreation;
	}

	public void setDateCreation(Date dateCreation) {
		this.dateCreation = dateCreation;
	}
	public Demographie getDemographie() {
	    return demographie;
	}

	public void setDemographie(Demographie demographie) {
	    this.demographie = demographie;
	}


	@Override
	public String toString() {
		return "Manga [idManga=" + idManga + ", nomManga=" + nomManga + ", prixManga=" + prixManga + ", dateCreation="
				+ dateCreation + "]";
	}
}

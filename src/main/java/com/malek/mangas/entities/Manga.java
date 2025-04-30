package com.malek.mangas.entities;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

@Entity
public class Manga {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idManga;
	
	@NotNull
	@Size (min = 4,max = 100)
	private String nomManga;
	
	@Min(value = 5)
	@Max(value = 10000)
	private Double prixManga;
	
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@PastOrPresent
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

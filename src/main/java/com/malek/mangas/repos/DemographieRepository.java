package com.malek.mangas.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.malek.mangas.entities.Demographie;

@RepositoryRestResource(path = "dem")
@CrossOrigin("http://localhost:4200/") 
public interface DemographieRepository extends JpaRepository<Demographie, Long> {

	List<Demographie> findAll();
	
}



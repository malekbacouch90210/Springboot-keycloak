package com.malek.mangas.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.malek.mangas.entities.Demographie;

public interface DemographieRepository extends JpaRepository<Demographie, Long> {

	List<Demographie> findAll();
	
}



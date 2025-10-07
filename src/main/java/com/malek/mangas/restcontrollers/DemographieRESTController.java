package com.malek.mangas.restcontrollers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.malek.mangas.entities.Demographie;
import com.malek.mangas.repos.DemographieRepository;

@RestController
@RequestMapping("/api/dem")
@CrossOrigin("*")
public class DemographieRESTController {
	
	@Autowired
	DemographieRepository demographieRepository;
	
	@RequestMapping(method=RequestMethod.GET)
	public List<Demographie> getAllCategories()
	{
		return demographieRepository.findAll();
	}
	
	@RequestMapping(value="/{id}",method = RequestMethod.GET)
	public Demographie getDemographieById(@PathVariable("id") Long id) {
		return demographieRepository.findById(id).get();
	}
	

}

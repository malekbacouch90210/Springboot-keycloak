package com.malek.mangas.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.malek.mangas.dto.MangaDTO;
import com.malek.mangas.entities.Demographie;
import com.malek.mangas.entities.Manga;
import com.malek.mangas.repos.DemographieRepository;
import com.malek.mangas.repos.MangaRepository;

@Service
public class MangaServiceImpl implements MangaService {
	@Autowired
	MangaRepository mangaRepository;
	
	@Autowired
	DemographieRepository demographieRepository;
	
	@Autowired
	ModelMapper modelMapper;

	@Override
	public MangaDTO saveManga(MangaDTO m) {
	    return convertEntityToDto(mangaRepository.save(convertDtoToEntity(m)));
	}


	@Override
	public MangaDTO updateManga(MangaDTO m) {
	    return convertEntityToDto(mangaRepository.save(convertDtoToEntity(m)));
	}


	@Override
	public void deleteManga(Manga m) {
		mangaRepository.delete(m);
	}

	@Override
	public void deleteMangaById(Long id) {
		mangaRepository.deleteById(id);
	}

	@Override
	public MangaDTO getManga(Long id) {
	    return convertEntityToDto(mangaRepository.findById(id).get());
	}

	@Override
	public List<MangaDTO> getAllMangas() {
	    return mangaRepository.findAll().stream()
	        .map(this::convertEntityToDto)
	        .collect(Collectors.toList());

	    // OU BIEN
	    /*
	    List<Manga> mangas = mangaRepository.findAll();
	    List<MangaDTO> listMangaDto = new ArrayList<>(mangas.size());
	    for (Manga m : mangas)
	        listMangaDto.add(convertEntityToDto(m));
	    return listMangaDto;
	    */
	}


	@Override
	public Page<Manga> getAllMangasParPage(int page, int size) {
		return mangaRepository.findAll(PageRequest.of(page, size));
	}
	
	@Override
	public List<Manga> findByNomManga(String nom) {
	    return mangaRepository.findByNomManga(nom);
	}

	@Override
	public List<Manga> findByNomMangaContains(String nom) {
	    return mangaRepository.findByNomMangaContains(nom);
	}

	@Override
	public List<Manga> findByNomPrix(String nom, Double prix) {
	    return mangaRepository.findByNomPrix(nom, prix);
	}

	@Override
	public List<Manga> findByDemographie(Demographie demographie) {
	    return mangaRepository.findByDemographie(demographie);
	}

	@Override
	public List<Manga> findByDemographieIdDem(Long id) {
	    return mangaRepository.findByDemographieIdDem(id);
	}

	@Override
	public List<Manga> findByOrderByNomMangaAsc() {
	    return mangaRepository.findByOrderByNomMangaAsc();
	}

	@Override
	public List<Manga> trierMangasNomsPrix() {
	    return mangaRepository.trierMangasNomsPrix();
	}
	
	

	@Override
	public List<Demographie> getAllDemographies() {
	    return demographieRepository.findAll();
	}
	
	@Override
	public MangaDTO convertEntityToDto(Manga manga) {
		modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.LOOSE);
	    MangaDTO mangaDTO = modelMapper.map(manga, MangaDTO.class);
	    return mangaDTO;
	}
	
	@Override
	public Manga convertDtoToEntity(MangaDTO mangaDto) {
		Manga manga = new Manga();
		manga = modelMapper.map(mangaDto, Manga.class);
		return manga;
//	    Manga manga = new Manga();
//	    manga.setIdManga(mangaDto.getIdManga());
//	    manga.setNomManga(mangaDto.getNomManga());
//	    manga.setPrixManga(mangaDto.getPrixManga());
//	    manga.setDateCreation(mangaDto.getDateCreation());
//	    manga.setDemographie(mangaDto.getDemographie());
//	    return manga;
	}




	
	
}

package com.backlogin.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backlogin.entities.Talhoes;
import com.backlogin.repository.TalhoesRepository;

@Service
public class TalhoesService {
	@Autowired
	private final TalhoesRepository talhoesRepository;
	
	public TalhoesService(TalhoesRepository talhoesRepository) {
		this.talhoesRepository = talhoesRepository;
	}
	
	public List<Talhoes> buscarTodosTalhoes() {
		return talhoesRepository.findAll();
	}
	
	public Talhoes buscarTalhoesPorId(Long idTalhoes) {
		Optional<Talhoes> talhoes = talhoesRepository.findById(idTalhoes);
		return talhoes.orElse(null);
	}
	
	public Talhoes salvarTalhoes(Talhoes Talhoes) {
		return talhoesRepository.save(Talhoes);
	}
	
	public Talhoes atualizarTalhoes(Long idTalhoes, Talhoes atTalhoes) {
		Optional<Talhoes> exeTalhoes = talhoesRepository.findById(idTalhoes);
		if (exeTalhoes.isPresent()) {
			atTalhoes.setIdTalhao(idTalhoes);
			return talhoesRepository.save(atTalhoes);
		} else {
			return null;
		}
	}
	
	public Boolean apagarTalhoes(Long idTalhoes) {
		Optional<Talhoes> exeTalhoes = talhoesRepository.findById(idTalhoes);
		if (exeTalhoes.isPresent()) {
			talhoesRepository.deleteById(idTalhoes);
			return true;
		} else {
			return false;
		}
	}

}

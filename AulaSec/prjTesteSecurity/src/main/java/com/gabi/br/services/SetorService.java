package com.gabi.br.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gabi.br.entities.Setor;
import com.gabi.br.repositories.SetorRepository;

@Service
public class SetorService {

	private SetorRepository setorRepository;
	
	@Autowired
	public SetorService (SetorRepository setorRepository) {
		this.setorRepository = setorRepository;
	}
	
	public Setor saveSetor(Setor setor) {
		return setorRepository.save(setor);
	}
	
	public Setor getSetorByid(Long id) {
		return setorRepository.findById(id).orElse(null);
	}
	
	public List<Setor> getAll(){
		return setorRepository.findAll();
	}
	
	public void deleteSetor(Long id) {
		setorRepository.deleteById(id);
	}
}

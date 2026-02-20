package br.com.one.alura.literalura.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.one.alura.literalura.model.Autor;
import br.com.one.alura.literalura.repository.AutorRepository;

@Service
public class AutorService {
	@Autowired
	AutorRepository autorRepository;
	
	public List<Autor> listarAutores() {
		return autorRepository.findAll();
	}
	
	public List<Autor> buscarAutoresVivosEmAno(Integer ano) {
		return autorRepository.autoresVivosNoAno(ano);
	}
}

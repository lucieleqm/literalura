package br.com.one.alura.literalura.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.one.alura.literalura.model.Idioma;
import br.com.one.alura.literalura.repository.IdiomaRepository;

@Service
public class IdiomaService {
	@Autowired
	IdiomaRepository idiomaRepository;
	
	public List<Idioma> listarIdiomas() {
		return idiomaRepository.findAll();
	}
}

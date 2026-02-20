package br.com.one.alura.literalura.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.one.alura.literalura.model.Autor;
import br.com.one.alura.literalura.model.DadosAutor;
import br.com.one.alura.literalura.model.DadosLivro;
import br.com.one.alura.literalura.model.Idioma;
import br.com.one.alura.literalura.model.Livro;
import br.com.one.alura.literalura.repository.AutorRepository;
import br.com.one.alura.literalura.repository.IdiomaRepository;
import br.com.one.alura.literalura.repository.LivroRepository;
import jakarta.transaction.Transactional;

@Service
public class LivroService {
	@Autowired
	private LivroRepository livroRepository;
	
	@Autowired
	private AutorRepository autorRepository;
	
	@Autowired
    private IdiomaRepository idiomaRepository;
	
	// Salvar Livros
	@Transactional
	public void salvarLivro(DadosLivro dadosLivro) {
		Livro livro = new Livro(dadosLivro);
		List<Autor> autoresPersistidos = new ArrayList<>();
		
		for(DadosAutor dadosAutor : dadosLivro.autores()) {
			Optional<Autor> autorExistente = autorRepository.findByNome(dadosAutor.nome());
			
			if(autorExistente.isPresent()) {
				autoresPersistidos.add(autorExistente.get());
			} else {
				Autor novoAutor = new Autor(dadosAutor);
				autoresPersistidos.add(autorRepository.save(novoAutor));
			}
		}
		
		List<Idioma> idiomasPersistidos = new ArrayList<>();

        for (String sigla : dadosLivro.idiomas()) { 
            Optional<Idioma> idiomaExistente = idiomaRepository.findBySigla(sigla);

            if (idiomaExistente.isPresent()) {
                idiomasPersistidos.add(idiomaExistente.get());
            } else {
                Idioma novoIdioma = new Idioma(sigla);
                idiomasPersistidos.add(idiomaRepository.save(novoIdioma));
            }
        }
        
        livro.setIdiomas(idiomasPersistidos);
		
		livro.setAutores(autoresPersistidos);
		livroRepository.save(livro);
	}
	
	
	public List<Livro> listarLivros() {
		return livroRepository.findAll();
	}
	
	public List<Livro> buscarLivrosPorIdioma(String sigla) {
		return livroRepository.findByIdiomasSigla(sigla);
	}
}

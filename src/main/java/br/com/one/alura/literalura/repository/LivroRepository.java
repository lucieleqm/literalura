package br.com.one.alura.literalura.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.one.alura.literalura.model.Livro;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {
	List<Livro> findAll();
	
	List<Livro> findByIdiomasSigla(String sigla);
}

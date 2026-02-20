package br.com.one.alura.literalura.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.one.alura.literalura.model.Idioma;

@Repository
public interface IdiomaRepository extends JpaRepository<Idioma, Long> {
	Optional<Idioma> findBySigla(String sigla);
	
	List<Idioma> findAll(); 
}

package br.com.one.alura.literalura.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.com.one.alura.literalura.model.Autor;

@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {
	List<Autor> findAll();
	
	Optional<Autor> findByNome(String nome);
	
	@Query("SELECT a FROM Autor a WHERE a.anoNascimento <= :ano AND (a.anoFalecimento >= :ano OR a.anoFalecimento IS NULL )")
	List<Autor> autoresVivosNoAno(Integer ano);
	
	
}

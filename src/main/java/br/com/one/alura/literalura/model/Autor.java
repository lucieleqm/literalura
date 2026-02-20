package br.com.one.alura.literalura.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="autores")
public class Autor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Integer anoNascimento;
	private Integer anoFalecimento;
	private String nome;
	
	@ManyToMany(mappedBy = "autores", fetch = FetchType.EAGER)
	private List<Livro> livros = new ArrayList<>();

	public Autor() {
	}

	public Autor(DadosAutor dadosAutor) {
		this.anoNascimento = dadosAutor.anoNascimento();
		this.anoFalecimento = dadosAutor.anoFalecimento();
		this.nome = dadosAutor.nome();
	}
	
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setLivros(List<Livro> livros) {
		this.livros = livros;
	}

	public List<Livro> getLivros() {
		return livros;
	}

	public Integer getAnoNascimento() {
		return anoNascimento;
	}

	public void setAnoNascimento(Integer anoNascimento) {
		this.anoNascimento = anoNascimento;
	}

	public Integer getAnoFalecimento() {
		return anoFalecimento;
	}

	public void setAnoFalecimento(Integer anoFalecimento) {
		this.anoFalecimento = anoFalecimento;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	@Override
	public String toString() {
		String titulosLivros = livros.stream()
	            .map(Livro::getTitulo)
	            .collect(Collectors.joining(", "));
		
		return """
				
				Autor: %s
				Ano de nascimento: %d
				anoFalecimento: %d
				Livros: [%s]
				""".formatted(nome, anoNascimento , anoFalecimento, titulosLivros);
	}
	
	

}

package br.com.one.alura.literalura.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "livros")
public class Livro {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String titulo;
	@ManyToMany(cascade = { CascadeType.MERGE }, fetch = FetchType.EAGER)
	@JoinTable(name = "livros_autores", joinColumns = @JoinColumn(name = "livro_id"), inverseJoinColumns = @JoinColumn(name = "autor_id"))
	private List<Autor> autores = new ArrayList<>();
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(name = "livro_idiomas", joinColumns = @JoinColumn(name = "livro_id"), inverseJoinColumns = @JoinColumn(name = "idioma_id"))
	private List<Idioma> idiomas = new ArrayList<>();
	private Integer numeroDeDownloads;

	public Livro() {
	}

	public Livro(DadosLivro dadosLivro) {
		this.titulo = dadosLivro.titulo();
		this.numeroDeDownloads = dadosLivro.numeroDeDownloads();
	}

	public void adicionarAutor(Autor autor) {
		this.autores.add(autor);
		autor.getLivros().add(this);
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public List<Autor> getAutores() {
		return autores;
	}

	public void setAutores(List<Autor> autores) {
		this.autores = autores;
	}

	public List<Idioma> getIdiomas() {
		return idiomas;
	}

	public void setIdiomas(List<Idioma> idiomas) {
		this.idiomas = idiomas;
	}

	public Integer getNumeroDeDownloads() {
		return numeroDeDownloads;
	}

	public void setNumeroDeDownloads(Integer numeroDeDownloads) {
		this.numeroDeDownloads = numeroDeDownloads;
	}

	@Override
	public String toString() {
		String nomeAutores = autores.stream().map(Autor::getNome).collect(Collectors.joining("/ "));
		String nomeIdiomas = idiomas.stream().map(Idioma::getNome).collect(Collectors.joining(" ,"));
		
		return """
				---------- LIVRO ----------
				Título: %s
				Autor: %s
				Idioma: %s
				Downloads: %d
				---------------------------
				""".formatted(titulo, nomeAutores, nomeIdiomas, numeroDeDownloads);
	}

	
}

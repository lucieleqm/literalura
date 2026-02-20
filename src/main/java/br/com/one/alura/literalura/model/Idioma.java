package br.com.one.alura.literalura.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "idiomas")
public class Idioma {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(unique = true)
	private String sigla;
	private String nome;
	@ManyToMany(mappedBy = "idiomas")
	private List<Livro> livros = new ArrayList<>();

	public Idioma() {}

	public Idioma(String sigla) {
		this.sigla = sigla;
		this.nome = fromSigla(sigla);
	}
	
	private String fromSigla(String sigla) {
		Locale locale = Locale.forLanguageTag(sigla);
		String nomeTraduzido = locale.getDisplayLanguage(new Locale("pt", "BR"));
		if (nomeTraduzido != null && !nomeTraduzido.isEmpty()) {
            return nomeTraduzido.substring(0, 1).toUpperCase() + nomeTraduzido.substring(1);
        }
		return sigla;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSigla() {
		return sigla;
	}

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public List<Livro> getLivros() {
		return livros;
	}

	public void setLivros(List<Livro> livros) {
		this.livros = livros;
	}

	@Override
	public String toString() {
		return sigla + " - " + nome;
	}

	
}

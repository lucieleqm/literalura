package br.com.one.alura.literalura.model;

import com.fasterxml.jackson.annotation.JsonAlias;

public record DadosAutor(@JsonAlias("birth_year") Integer anoNascimento,
						 @JsonAlias("death_year") Integer anoFalecimento, 
						 @JsonAlias("name") String nome) {

}

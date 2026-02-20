package br.com.one.alura.literalura.service;

public interface IConverteDados {
	<T> T obterDados(String json, Class<T> classe);
}

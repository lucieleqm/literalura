package br.com.one.alura.literalura.main;

import java.util.List;
import java.util.Scanner;

import br.com.one.alura.literalura.model.Autor;
import br.com.one.alura.literalura.model.DadosResultado;
import br.com.one.alura.literalura.model.Idioma;
import br.com.one.alura.literalura.model.Livro;
import br.com.one.alura.literalura.service.AutorService;
import br.com.one.alura.literalura.service.ConsumoApi;
import br.com.one.alura.literalura.service.ConverteDados;
import br.com.one.alura.literalura.service.IdiomaService;
import br.com.one.alura.literalura.service.LivroService;


public class Main {
	private Scanner leitura = new Scanner(System.in);
	private ConsumoApi consulta = new ConsumoApi();
	private ConverteDados conversor = new ConverteDados();

	private final String ENDERECO_BASE = "https://gutendex.com";
	

	private LivroService livroService;
	private AutorService autorService;
	private IdiomaService idiomaService;
	
	public Main(LivroService service, AutorService autorService, IdiomaService idiomaService) {
        this.livroService = service;
        this.autorService = autorService;
        this.idiomaService = idiomaService;
    }
	

	public void exibeMenu() {
		var opcao = -1;
		while (opcao != 8) {
			var menu = """
					-------------------------------
					Escolha o número da sua opção:

					1- buscar livro pelo título
					2- listar livros registrados
					3- listar autores registrados
					4- listar autores vivos em um determinado ano
					5- listar livros em um determinado idioma
					8- sair
					""";

			System.out.println(menu);
			opcao = leitura.nextInt();
			leitura.nextLine();

			switch (opcao) {
			case 1: {
				buscarLivroWeb();
				break;
			}
			case 2: 
				listarLivrosRegistrados();
				break;
			case 3: 
				listarAutoresRegistrados();
				break;
			case 4:
				buscarAutoresVivos();
				break;
			case 5:
				buscarLivrosNoIdioma();
				break;
			case 8:
				System.out.println("\nSaindo...");
				break;

			default:
				throw new IllegalArgumentException("Opção inválida");
			}
		}
	}

	private void buscarLivroWeb() {
		System.out.println("Digite o título do livro para busca: ");
		var titulo = leitura.nextLine();
		String json = consulta.obterDados(ENDERECO_BASE + "/books/?search=" + titulo.replace(" ", "%20").toLowerCase());
		DadosResultado result =  conversor.obterDados(json, DadosResultado.class);
		
		// Verifica se o livro foi encontrado
		if (result != null && result.livros() != null && !result.livros().isEmpty()) {
		    livroService.salvarLivro(result.livros().get(0));
		    System.out.println("Livro salvo com sucesso!");
		} else {
		    System.out.println("Nenhum livro encontrado com o título '" + titulo + "'.");
		}
	}
	
	private void listarLivrosRegistrados() {
		List<Livro> livros = livroService.listarLivros();
		livros.stream().forEach(l -> System.out.println(l.toString()));
	}
	
	private void listarAutoresRegistrados() {
		List<Autor> autores = autorService.listarAutores();
		System.out.println("\n-------- AUTORES --------");
		autores.stream().forEach(System.out::println);
	}
	
	private void buscarAutoresVivos() {
		System.out.println("Digite o ano desejado: ");
		var ano = leitura.nextInt();
		leitura.nextLine();
		List<Autor> autoresVivos = autorService.buscarAutoresVivosEmAno(ano);
		System.out.println("\n-------- AUTORES --------");
		autoresVivos.forEach(System.out::println);
	}
	 
	
	private void buscarLivrosNoIdioma() {
		listarIdiomas();
		System.out.println("digite a sigla do idioma desejado: ");
		var sigla = leitura.nextLine();
		List<Livro> livrosbyIdioma = livroService.buscarLivrosPorIdioma(sigla);
		livrosbyIdioma.forEach(System.out::println);
	}
	
	private void listarIdiomas() {
		List<Idioma> idiomas = idiomaService.listarIdiomas();
		idiomas.forEach(System.out::println);
	}
	
	
}

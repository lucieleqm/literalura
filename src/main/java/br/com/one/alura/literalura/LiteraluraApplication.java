package br.com.one.alura.literalura;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import br.com.one.alura.literalura.main.Main;
import br.com.one.alura.literalura.service.AutorService;
import br.com.one.alura.literalura.service.IdiomaService;
import br.com.one.alura.literalura.service.LivroService;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {
	
	@Autowired
    private LivroService livroService;
	
	@Autowired
	private AutorService autorService;
	
	@Autowired
	private IdiomaService idiomaService;
	
	public static void main(String[] args) {
		SpringApplication.run(LiteraluraApplication.class, args);
	}
	
	@Override
	public void run(String... args) throws Exception {
		Main principal = new Main(livroService, autorService, idiomaService);
		principal.exibeMenu();
	}


}

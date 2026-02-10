package br.com.leandro.screem_match;

import br.com.leandro.screem_match.model.DadosSerie;
import br.com.leandro.screem_match.service.ConsumoApi;
import br.com.leandro.screem_match.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreemMatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreemMatchApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        var consumoApi = new ConsumoApi();
        var json = consumoApi.obterDados("https://www.omdbapi.com/?t=gilmore+girls&apikey=6585022c");
        ConverteDados conversor = new ConverteDados();
        conversor.obterDados(json, DadosSerie.class);
    }
}

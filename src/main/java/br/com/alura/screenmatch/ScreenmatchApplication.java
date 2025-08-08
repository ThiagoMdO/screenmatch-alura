package br.com.alura.screenmatch;

import br.com.alura.screenmatch.model.dto.DadosEpisodio;
import br.com.alura.screenmatch.model.dto.DadosSerie;
import br.com.alura.screenmatch.model.dto.DadosTemporada;
import br.com.alura.screenmatch.principal.Principal;
import br.com.alura.screenmatch.principal.Programa1;
import br.com.alura.screenmatch.services.ConsumoApi;
import br.com.alura.screenmatch.services.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Programa1 programa1 = new Programa1();
		programa1.executar();

//		Principal principal = new Principal();
//		principal.exibitMenu();


//		ConsumoApi consumoApi = new ConsumoApi();
//		ConverteDados converteDados = new ConverteDados();
//
//		var json = consumoApi.obterDados("https://www.omdbapi.com/?t=gilmore+girls&apikey=6585022c");
////		System.out.println(json);
//
////		json = consumoApi.obterDados("https://coffee.alexflipnote.dev/random.json");
////		System.out.println();
////		System.out.println(json);
//
//
//		var serie = converteDados.obterDados(json, DadosSerie.class);
//		System.out.println(serie);
//
//		json = consumoApi.obterDados("https://www.omdbapi.com/?t=gilmore+girls&season=1&episode=2&apikey=6585022c");
//
//		DadosEpisodio episodio = converteDados.obterDados(json, DadosEpisodio.class);
//		System.out.println(episodio);
//
//		List<DadosTemporada> temporadas = new ArrayList<>();
//
//		for (int i = 1; i <= serie.totalTemporada(); i++) {
//			json = consumoApi.obterDados("https://www.omdbapi.com/?t=gilmore+girls&season="+i+"&apikey=6585022c");
//			DadosTemporada dadosTemporada = converteDados.obterDados(json, DadosTemporada.class);
//			temporadas.add(dadosTemporada);
//		}
//
//		temporadas.forEach(System.out::println);

	}
}

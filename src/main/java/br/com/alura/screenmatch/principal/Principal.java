package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.model.dto.DadosEpisodio;
import br.com.alura.screenmatch.model.dto.DadosSerie;
import br.com.alura.screenmatch.model.dto.DadosTemporada;
import br.com.alura.screenmatch.services.ConsumoApi;
import br.com.alura.screenmatch.services.ConverteDados;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Principal {

    private Scanner leitura = new Scanner(System.in);

    private final String ENDERECO = "https://www.omdbapi.com/?t=";

    private final String API_KEY = "&apikey=6585022c";

    private final ConsumoApi consumoApi = new ConsumoApi();

    private final ConverteDados convertor = new ConverteDados();

    public void exibitMenu() {
        System.out.println("Digite o nome da série para a busca");
        String nomeSerie = leitura.nextLine();

//        "https://www.omdbapi.com/?t=gilmore+girls&apikey=6585022c"
        var json = consumoApi.obterDados(ENDERECO + nomeSerie.replace(" ", "+") + API_KEY);
        DadosSerie dados = convertor.obterDados(json, DadosSerie.class);
        System.out.println(dados);

        List<DadosTemporada> temporadas = new ArrayList<>();

        for (int i = 1; i <= dados.totalTemporada(); i++) {
            json = consumoApi.obterDados(ENDERECO + nomeSerie.replace(" ", "+") + "&season=" + i + API_KEY);
            DadosTemporada dadosTemporada = convertor.obterDados(json, DadosTemporada.class);
            temporadas.add(dadosTemporada);
        }
//        temporadas.forEach(System.out::println);

        temporadas.forEach(temporada -> temporada.episodios().forEach(System.out::println));

        List<DadosEpisodio> dadosEpisodios = temporadas.stream()
                .flatMap(t -> t.episodios().stream())
                .toList();
        List<DadosEpisodio> avaliacaoDecrescente = dadosEpisodios.stream()
                .filter(e -> !e.avaliacao().equalsIgnoreCase("N/A"))
                .sorted(Comparator.comparing(DadosEpisodio::avaliacao).reversed())
                .limit(5)
                .toList();

        System.out.println(avaliacaoDecrescente);

    }
}

package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.model.dto.DadosEpisodio;
import br.com.alura.screenmatch.model.dto.DadosSerie;
import br.com.alura.screenmatch.model.dto.DadosTemporada;
import br.com.alura.screenmatch.model.dto.Episodio;
import br.com.alura.screenmatch.services.ConsumoApi;
import br.com.alura.screenmatch.services.ConverteDados;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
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
//        System.out.println(dados);

        List<DadosTemporada> temporadas = new ArrayList<>();

        for (int i = 1; i <= dados.totalTemporada(); i++) {
            json = consumoApi.obterDados(ENDERECO + nomeSerie.replace(" ", "+") + "&season=" + i + API_KEY);
            DadosTemporada dadosTemporada = convertor.obterDados(json, DadosTemporada.class);
            temporadas.add(dadosTemporada);
        }
//        temporadas.forEach(System.out::println);

//        temporadas.forEach(temporada -> temporada.episodios().forEach(System.out::println));

        List<DadosEpisodio> dadosEpisodios = temporadas.stream()
                .flatMap(t -> t.episodios().stream())
                .toList();
//        dadosEpisodios.stream()
//                .filter(e -> !e.avaliacao().equalsIgnoreCase("N/A"))
//                .peek(e -> System.out.println("Filtro N/A " + e))
//                .sorted(Comparator.comparing(DadosEpisodio::avaliacao).reversed())
//                .peek(e -> System.out.println("Ordenação " + e))
//                .limit(5)
//                .peek(e -> System.out.println("Limite " + e))
//                .map(e -> e.titulo().toUpperCase())
//                .peek(e -> System.out.println("To Upercase " + e))
//                .forEach(System.out::println);




//        System.out.println(avaliacaoDecrescente);

        List<Episodio> episodios = temporadas.stream()
            .flatMap(t -> t.episodios().stream()
                .sorted(Comparator.comparing(DadosEpisodio::avaliacao).reversed())
                .limit(5)
                .map(d -> new Episodio(t.numero(), d)))
        .toList();

//        System.out.println("Digite um trecho do nome do episódio");
//        var trecho = leitura.nextLine();
//        Optional<Episodio> ep = episodios.stream()
//            .filter(e -> e.getTitulo().toUpperCase().contains(trecho.toUpperCase()))
//            .findFirst();
//        System.out.println(ep);

//        episodios.forEach(System.out::println);

//        System.out.println("A partir de qual ano você deseja ver os episodios");
//        var ano = leitura.nextInt();
//        leitura.nextLine();
//
//        LocalDate dataBusca = LocalDate.of(ano, 1, 1);
//
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//
//        episodios.stream()
//            .filter(e -> e.getDataLancemento() != null && e.getDataLancemento().isAfter(dataBusca))
//        .forEach(e -> System.out.println(
//            "Temporada: " + e.getTemporada() +
//                "Episódio: " + e.getTitulo() +
//                "Data lançamento: " + e.getDataLancemento().format(formatter)
//        ));

        Map<Integer, Double> avaliacoesPorTemporada = episodios.stream()
            .filter(e -> !e.getAvaliacao().equals(0.0))
            .collect(
                Collectors.groupingBy(Episodio::getTemporada,
                Collectors.averagingDouble(Episodio::getAvaliacao)));

        System.out.println(avaliacoesPorTemporada);

        DoubleSummaryStatistics eppMaiorNota = episodios.stream()
            .filter(e -> !e.getAvaliacao().equals(0.0))
            .collect(Collectors.summarizingDouble(Episodio::getAvaliacao));

        System.out.println("Média" + eppMaiorNota.getAverage());
        System.out.println("Maior nota" + eppMaiorNota.getMax());
        System.out.println("Menor nota" + eppMaiorNota.getMin());


    }
}

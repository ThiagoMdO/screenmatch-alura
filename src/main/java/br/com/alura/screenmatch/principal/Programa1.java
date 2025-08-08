package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.model.dto.Produto;

import java.util.*;
import java.util.stream.Collectors;

public class Programa1 {

    public void executar(){
        List<Integer> numeros = Arrays.asList(10, 20, 30, 40, 50);

        System.out.println("-------- 1 -----------");
        Optional<Integer> higher = numeros.stream().max(Integer::compareTo);
        System.out.println("1 - " + higher);

        System.out.println("-------- 2 -----------");
        List<String> palavras = Arrays.asList("java", "strem", "lambda", "code");
        Map<Integer, List<String>> objPalavras = palavras.stream()
            .collect(
                Collectors.groupingBy(String::length));
        System.out.println("2 - " + objPalavras);

        System.out.println("-------- 3 -----------");
        List<String> nomes = Arrays.asList("Alice", "Bob", "Charlie");
        String resultNomes = nomes.stream()
        .collect(Collectors.joining(", "));
        System.out.println("3 - " + resultNomes);

        System.out.println("-------- 4 -----------");
        List<Integer> numerosSoma = Arrays.asList(1,2,3,4,5,6);
        int somdaDosQuadrados = numerosSoma.stream()
            .filter(n -> n % 2 == 0)
            .map(n -> n*n)
            .peek(e -> System.out.println("map " + e))
            .reduce(0, Integer::sum);

        System.out.println("4 - " + somdaDosQuadrados);

        System.out.println("-------- 5 -----------");
        List<Integer> numerosSeparador = Arrays.asList(1,2,3,4,5,6);
        Map<Boolean, List<Integer>> particionado =  numerosSeparador.stream()
            .collect(Collectors.partitioningBy(n -> n % 2 == 0));

        System.out.println("Pares: " + particionado.get(true));
        System.out.println("Ímpares: " + particionado.get(false));

        System.out.println("-------- 6 -----------");
        List<Produto> produtos = Arrays.asList(
            new Produto("Smartphone", 800.0, "Eletrônicos"),
            new Produto("Notbook", 1500.0, "Eletrônicos"),
            new Produto("Teclado", 200.0, "Eletrônicos"),
            new Produto("Cadeira", 300.0, "Móveis"),
            new Produto("Monitor", 900.0, "Eletrônicos"),
            new Produto("Mesa", 700.0, "Móveis"),
            new Produto("Caneta", 2.0, "Papelaria")
        );

        Map<String, List<Produto>> eletronicosMenorQueMil = produtos.stream()
            .filter(p -> p.getCategoria().equalsIgnoreCase("eletrônicos")
                    && p.getPreco() < 1000.0)
            .peek(pk -> System.out.println("Filter: " + pk))
            .sorted(Comparator.comparing(Produto::getPreco))
            .peek(pk -> System.out.println("Sort: " + pk))
            .collect(Collectors.groupingBy(
                Produto::getNome,
                LinkedHashMap::new,
                Collectors.toList()
            ));

        System.out.println(eletronicosMenorQueMil);

        System.out.println("-------- 7 -----------");
        Map<String, Long> itensPorCategoria = produtos.stream()
        .collect(
            Collectors.groupingBy(Produto::getCategoria, Collectors.counting())
        );

        System.out.println(itensPorCategoria);

        System.out.println("-------- 8 -----------");
        Map<String, Optional<Produto>> maisCaroPorCategoria = produtos.stream()
        .collect(Collectors.groupingBy(
            Produto::getCategoria,
            Collectors.maxBy(Comparator.comparingDouble(Produto::getPreco))
        ));
        System.out.println(maisCaroPorCategoria);

        System.out.println("-------- 9 -----------");
        Map<String, Double> precoTotalProdutosPorCategoria = produtos.stream()
        .collect(Collectors.groupingBy(
            Produto::getCategoria,
            Collectors.summingDouble(Produto::getPreco)
        ));
        System.out.println(precoTotalProdutosPorCategoria);
    }
}

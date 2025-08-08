package br.com.alura.screenmatch.model.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosEpisodio(

        @JsonAlias({"Title", "title"})
        String titulo,

        @JsonAlias({"Episode", "episode"})
        Integer numero,

        @JsonAlias("imdbRating")
        String avaliacao,

        @JsonAlias({"Released", "released"})
        String dataLancamento
) {
}

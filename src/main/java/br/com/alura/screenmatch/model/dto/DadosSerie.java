package br.com.alura.screenmatch.model.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosSerie(

        @JsonAlias({"Title", "title", "titulo"})
        String titulo,

        @JsonAlias("totalSeasons")
        Integer totalTemporada,

        @JsonAlias("imdbRating")
        String avaliacao,

        @JsonProperty("Type")
        String type
) {
}

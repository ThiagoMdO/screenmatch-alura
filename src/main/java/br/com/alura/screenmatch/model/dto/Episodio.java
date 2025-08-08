package br.com.alura.screenmatch.model.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

@Getter
@Setter
public class Episodio {
    private Integer temporada;
    private String titulo;
    private Integer numero;
    private Double avaliacao;
    private LocalDate dataLancemento;

    public Episodio(Integer numTemporada, DadosEpisodio dadosEpisodio) {
        this.temporada = numTemporada;
        titulo = dadosEpisodio.titulo();
        numero = dadosEpisodio.numero();
        try {
            avaliacao = Double.valueOf(dadosEpisodio.avaliacao());
            dataLancemento = LocalDate.parse(dadosEpisodio.dataLancamento());
        } catch (NumberFormatException e) {
            avaliacao = 0.0;
        } catch (DateTimeParseException e) {
            dataLancemento = null;
        }

    }

    @Override
    public String toString() {
        return
        "avaliacao=" + avaliacao +
        ", temporada=" + temporada +
        ", titulo='" + titulo + '\'' +
        ", numero=" + numero +
        ", dataLancemento=" + dataLancemento;
    }
}

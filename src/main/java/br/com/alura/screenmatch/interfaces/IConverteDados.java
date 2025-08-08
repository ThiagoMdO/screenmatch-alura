package br.com.alura.screenmatch.interfaces;

import br.com.alura.screenmatch.model.dto.DadosSerie;

public interface IConverteDados {
    <T> T obterDados(String json, Class<T> tClass);
}

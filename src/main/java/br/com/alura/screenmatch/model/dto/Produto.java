package br.com.alura.screenmatch.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Produto {
    private String nome;
    private Double preco;
    private String categoria;

    @Override
    public String toString() {
        return
        "categoria='" + categoria + '\'' +
        ", nome='" + nome + '\'' +
        ", preco=" + preco;
    }
}

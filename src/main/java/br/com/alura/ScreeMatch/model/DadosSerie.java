package br.com.alura.ScreeMatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

//JsonProperty - serve para deserialization e serialization
//JsonAlias - serve somente para satelização.
//Lembrado que json alias vem da utilização do jackson que esta no pom , dentro de dependecias.
@JsonIgnoreProperties(ignoreUnknown = true)
//Ignora o que não foi declarado, filtrando as funções somente que são utilizadas.

public record DadosSerie(@JsonAlias("Title") String titulo,
                         @JsonAlias("totalSeasons") Integer totalTemporadas,
                         @JsonAlias("imdbRating") String avaliacao ) {
}

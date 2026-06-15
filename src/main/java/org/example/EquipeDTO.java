package org.example;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public class EquipeDTO {

    private Integer id;
    private String nome;
    private String sigla;
    private String modalidade;
    private String categoria;
    private String capitao;
    private String tecnico;
    private int quantidadeDeAtletas;
    private LocalDate fundacao;
    private String status;
}

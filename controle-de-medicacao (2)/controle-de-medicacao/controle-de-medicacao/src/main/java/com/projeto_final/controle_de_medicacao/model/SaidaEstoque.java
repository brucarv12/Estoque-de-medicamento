package com.projeto_final.controle_de_medicacao.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity(name = "saidaEstoque")
@Table(name = "saidaEstoque")
public class SaidaEstoque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSaidaEstoque;

    private LocalDate dataSaidaEstoque;
    private Integer quantidade;
    private String destino;

    @ManyToOne
    @JoinColumn(name = "idMedicamento")
    @JsonIgnoreProperties({"saidaEstoque", "entradaEstoque", "fornecedor"})
    private Medicamento medicamento;

}

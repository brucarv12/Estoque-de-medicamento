package com.projeto_final.controle_de_medicacao.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@Entity(name = "entrada_estoque")
@Table(name = "entrada_estoque")

public class EntradaEstoque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEntradaEstoque;

    private LocalDate dataEntradaEstoque;
    private Integer quantidade;

    @ManyToOne
    @JoinColumn(name = "idMedicamento")
    @JsonIgnoreProperties({"saidaEstoque", "entradaEstoque", "fornecedor"})
    private Medicamento medicamento;

    @ManyToOne
    @JoinColumn(name = "idFornecedor")
    @JsonIgnoreProperties({"medicamento", "entradaEstoque"})
    private  Fornecedor fornecedor;
}

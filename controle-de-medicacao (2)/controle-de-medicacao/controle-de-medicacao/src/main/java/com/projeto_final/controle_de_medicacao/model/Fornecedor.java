package com.projeto_final.controle_de_medicacao.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@Entity(name = "fornecedor")
@Table(name = "fornecedor")
public class Fornecedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idFornecedor;

    private String nome;
    private String telefone;
    private String email;
    private String cnpj;
    private String logradouro;

    @ManyToMany(mappedBy = "fornecedor")
    @JsonIgnoreProperties({"fornecedor", "categoria"})
    private Set<Medicamento> medicamento;

    @OneToMany(mappedBy = "fornecedor")
    @JsonIgnoreProperties({"fornecedor"})
    private Set<EntradaEstoque> entradaEstoque;

}

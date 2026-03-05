package com.projeto_final.controle_de_medicacao.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;
import java.util.HashSet;

@Getter
@Setter
@Entity(name = "medicamento")
@Table(name = "medicamento")

public class Medicamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMedicamento;
    private String nome;
    private Integer quantidade;
    private Double precoUnitario;

    @ManyToOne
    @JoinColumn(name = "idCategoria")
    @JsonIgnoreProperties({"medicamento"})
    private Categoria categoria;

    @OneToMany(mappedBy = "medicamento")
    @JsonIgnoreProperties({"medicamento"})
    private Set<SaidaEstoque> saidaEstoque = new HashSet<>();

    @OneToMany(mappedBy = "medicamento")
    @JsonIgnoreProperties({"medicamento"})
    private Set<EntradaEstoque> entradaEstoque = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "medicamentoFornecedor",
            joinColumns = @JoinColumn(name = "idMedicamento"),
            inverseJoinColumns = @JoinColumn(name = "idFornecedor")
    )
    @JsonIgnoreProperties({"medicamento"})
    private Set<Fornecedor> fornecedor = new HashSet<>();

    public Medicamento() {}

    public Medicamento(Long idMedicamento, String nome, Integer quantidade, Double precoUnitario) {
        this.idMedicamento = idMedicamento;
        this.nome = nome;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }
}

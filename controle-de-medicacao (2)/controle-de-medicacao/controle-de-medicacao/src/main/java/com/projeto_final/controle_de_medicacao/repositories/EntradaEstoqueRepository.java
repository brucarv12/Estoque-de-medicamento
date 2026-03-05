package com.projeto_final.controle_de_medicacao.repositories;

import com.projeto_final.controle_de_medicacao.model.EntradaEstoque;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EntradaEstoqueRepository  extends JpaRepository<EntradaEstoque,  Long> {
}

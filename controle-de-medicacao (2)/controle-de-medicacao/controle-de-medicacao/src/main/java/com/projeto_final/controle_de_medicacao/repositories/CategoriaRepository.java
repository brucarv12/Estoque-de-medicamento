package com.projeto_final.controle_de_medicacao.repositories;

import com.projeto_final.controle_de_medicacao.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository  extends JpaRepository<Categoria,  Long> {
}

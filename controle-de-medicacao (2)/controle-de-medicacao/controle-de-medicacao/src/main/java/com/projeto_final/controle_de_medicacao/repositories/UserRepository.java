package com.projeto_final.controle_de_medicacao.repositories;

import com.projeto_final.controle_de_medicacao.model.User.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}

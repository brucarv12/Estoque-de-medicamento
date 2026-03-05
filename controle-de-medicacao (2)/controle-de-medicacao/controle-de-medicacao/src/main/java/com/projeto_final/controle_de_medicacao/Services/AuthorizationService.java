package com.projeto_final.controle_de_medicacao.Services;

import com.projeto_final.controle_de_medicacao.model.User.User;
import com.projeto_final.controle_de_medicacao.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthorizationService implements UserDetailsService {

    @Autowired
    UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {
        Optional<User> user = repository.findByEmail(email);

        if (user.isPresent()) {
            return user.get();
        }
        else {
            throw new UsernameNotFoundException("Usuário não encontrado" + email);
        }
    }
}

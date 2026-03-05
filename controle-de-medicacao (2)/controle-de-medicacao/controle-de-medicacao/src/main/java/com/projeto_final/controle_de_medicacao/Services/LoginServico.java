package com.projeto_final.controle_de_medicacao.Services;

import com.projeto_final.controle_de_medicacao.model.User.UserRole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.projeto_final.controle_de_medicacao.Security.TokenJWT;
import com.projeto_final.controle_de_medicacao.Security.TokenService;
import com.projeto_final.controle_de_medicacao.dto.LoginDto;
import com.projeto_final.controle_de_medicacao.dto.RegistroDto;
import com.projeto_final.controle_de_medicacao.model.User.User;
import com.projeto_final.controle_de_medicacao.repositories.UserRepository;

@Service
public class LoginServico {

    @Autowired
    private UserRepository usuarioRepositorio;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private TokenService tokenService;

    public boolean cadastrar(RegistroDto registroDto) {
        try {
            if (usuarioRepositorio.existsByEmail(registroDto.email())) {
                return false;
            }

           User usuario = new User();
            usuario.setEmail(registroDto.email());
            usuario.setPassword(passwordEncoder.encode(registroDto.password()));

            if (registroDto.email().contains("admin") || registroDto.email().contains("admin@teste.com")) {
                usuario.setRole(UserRole.ADMIN);
            }
            else {
                usuario.setRole(UserRole.USER);
            }

            usuarioRepositorio.save(usuario);
                return true;
        }
            catch (Exception e) {
                e.printStackTrace();
                return false;
        }
    }

    public ResponseEntity<TokenJWT> login(LoginDto loginDTO) throws Exception {
        try {
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                    loginDTO.email(), loginDTO.password());

            Authentication authentication = authManager.authenticate(authenticationToken);
            User usuario = (User) authentication.getPrincipal();
            String token = tokenService.gerarToken(usuario);

            return ResponseEntity.ok(new TokenJWT(token));
        } catch (BadCredentialsException e) {
            throw new Exception("Credenciais inválidas");
        }
    }
}
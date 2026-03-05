package com.projeto_final.controle_de_medicacao.controller;

import com.projeto_final.controle_de_medicacao.Security.TokenJWT;
import com.projeto_final.controle_de_medicacao.Services.LoginServico;
import com.projeto_final.controle_de_medicacao.dto.LoginDto;
import com.projeto_final.controle_de_medicacao.dto.RegistroDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@io.swagger.v3.oas.annotations.tags.Tag(name = "1. Autenticação")
public class AutenticadorController {

    private final LoginServico loginServico;

    public AutenticadorController(LoginServico loginServico) {
        this.loginServico = loginServico;
    }

    @PostMapping("/email")
    public ResponseEntity<?> login(@RequestBody LoginDto loginDTO) {
        try {
            TokenJWT token = loginServico.login(loginDTO).getBody();
            return ResponseEntity.ok(token);
        } catch (Exception e) {
            return ResponseEntity.status(401).body("Credenciais inválidas");
        }
    }

    @PostMapping("/registro")
    public ResponseEntity<String> cadastro(@RequestBody RegistroDto registroDto) {
        boolean sucesso = loginServico.cadastrar(registroDto);

        if (sucesso) {
            return ResponseEntity.status(201).body("Usuário cadastrado com sucesso!");
        } else {
            return ResponseEntity.status(400).body("E-mail já cadastrado");
        }
    }
}
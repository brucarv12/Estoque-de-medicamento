package com.projeto_final.controle_de_medicacao.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Optional;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.projeto_final.controle_de_medicacao.model.User.User;
import com.projeto_final.controle_de_medicacao.repositories.UserRepository;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UserRepository userRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Headers", "Authorization, Content-Type");

            String requestURI = request.getRequestURI();

        // Permite Swagger
        if (isSwaggerRequest(requestURI)) {
            System.out.println("Acesso permitido para vinculações");
            filterChain.doFilter(request, response);
            return;
        }

        try {
            String tokenJwt = recuperarToken(request);

            if (tokenJwt != null) {
                String email = tokenService.validarToken(tokenJwt);
                Optional<User> userOptional = userRepository.findByEmail(email);

                if (userOptional.isPresent()) {
                    User usuario = userOptional.get();
                    UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                            usuario, null, usuario.getAuthorities());
                    SecurityContextHolder.getContext().setAuthentication(auth);
                    System.out.println("Usuario autenticado: " + usuario.getEmail());
                    System.out.println("Authorites: " + usuario.getAuthorities());
                }
            }
        } catch (Exception e) {

        }
        System.out.println("SecurityContext: " + SecurityContextHolder.getContext().getAuthentication());
            filterChain.doFilter(request, response);
    }

    private boolean isSwaggerRequest(String requestURI) {
        return
                requestURI.startsWith("/swagger-ui") ||
                requestURI.startsWith("/v3/api-docs") ||
                requestURI.startsWith("/api-docs") ||
                requestURI.startsWith("/swagger-resources") ||
                requestURI.startsWith("/webjars") ||
                requestURI.startsWith("/configuration") ||
                requestURI.equals("/swagger-ui.html") ||
                requestURI.equals("/favicon.ico") ||
                requestURI.contains(".css") ||
                requestURI.contains(".js") ||
                requestURI.contains(".png");
    }

    private String recuperarToken(HttpServletRequest request) {

        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader.replace("Bearer ", "").trim();
        }
        return null;
    }
}

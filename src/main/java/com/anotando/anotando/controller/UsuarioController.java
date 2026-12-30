package com.anotando.anotando.controller;

import com.anotando.anotando.dto.*;
import com.anotando.anotando.entity.Usuario;
import com.anotando.anotando.repository.UsuarioRepository;
import com.anotando.anotando.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;
    private final TokenService tokens;

    public UsuarioController(UsuarioRepository repository, PasswordEncoder encoder, TokenService tokens) {
        this.repository = repository;
        this.encoder = encoder;
        this.tokens = tokens;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void cadastrar(@Valid @RequestBody CadastroRequest dados) {
        String email = dados.email().trim().toLowerCase();
        if (repository.existsByEmailIgnoreCase(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email já cadastrado!");
        }
        Usuario usuario = new Usuario();
        usuario.setNome(dados.nome().trim());
        usuario.setEmail(email);
        usuario.setSenha(encoder.encode(dados.senha()));
        repository.save(usuario);
    }

    @PostMapping("/login")
    public LoginResponse logar(@Valid @RequestBody LoginRequest dados) {
        Usuario usuario = repository.findFirstByEmailIgnoreCaseOrderByIdAsc(dados.email().trim())
                .filter(u -> encoder.matches(dados.senha(), u.getSenha()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "E-mail ou senha incorretos!"));
        return new LoginResponse(tokens.gerar(usuario), usuario.getNome());
    }
}

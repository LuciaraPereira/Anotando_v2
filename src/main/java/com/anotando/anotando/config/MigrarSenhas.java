package com.anotando.anotando.config;

import com.anotando.anotando.repository.UsuarioRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

// Criptografa as senhas antigas (texto puro). Pode apagar depois de rodar em produção.
@Component
public class MigrarSenhas implements ApplicationRunner {
    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;

    public MigrarSenhas(UsuarioRepository repository, PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    @Override
    public void run(ApplicationArguments args) {
        repository.findAll().stream()
                .filter(u -> !u.getSenha().matches("^\\$2[aby]\\$.{56}$"))
                .forEach(u -> {
                    u.setSenha(encoder.encode(u.getSenha()));
                    repository.save(u);
                });
    }
}

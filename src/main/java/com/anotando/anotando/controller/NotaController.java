package com.anotando.anotando.controller;

import com.anotando.anotando.dto.*;
import com.anotando.anotando.entity.Nota;
import com.anotando.anotando.repository.NotaRepository;
import com.anotando.anotando.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

// O dono da nota vem sempre do token, nunca da URL
@RestController
@RequestMapping("/api/notas")
public class NotaController {
    private final NotaRepository notas;
    private final UsuarioRepository usuarios;

    public NotaController(NotaRepository notas, UsuarioRepository usuarios) {
        this.notas = notas;
        this.usuarios = usuarios;
    }

    @GetMapping
    public List<NotaResponse> listar(@AuthenticationPrincipal Jwt jwt) {
        return notas.findByUsuarioIdOrderByIdAsc(id(jwt)).stream().map(NotaResponse::de).toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NotaResponse criar(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody NotaRequest dados) {
        Nota nota = new Nota();
        nota.setUsuario(usuarios.getReferenceById(id(jwt)));
        return salvar(nota, dados);
    }

    @PutMapping("/{notaId}")
    public NotaResponse editar(@AuthenticationPrincipal Jwt jwt, @PathVariable Long notaId,
                               @Valid @RequestBody NotaRequest dados) {
        return salvar(buscar(notaId, jwt), dados);
    }

    @DeleteMapping("/{notaId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@AuthenticationPrincipal Jwt jwt, @PathVariable Long notaId) {
        notas.delete(buscar(notaId, jwt));
    }

    private Long id(Jwt jwt) {
        return Long.valueOf(jwt.getSubject());
    }

    private Nota buscar(Long notaId, Jwt jwt) {
        return notas.findByIdAndUsuarioId(notaId, id(jwt))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nota não encontrada"));
    }

    private NotaResponse salvar(Nota nota, NotaRequest dados) {
        nota.setTitle(dados.title());
        nota.setDescription(dados.description());
        return NotaResponse.de(notas.save(nota));
    }
}

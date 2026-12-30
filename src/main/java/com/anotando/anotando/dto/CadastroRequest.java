package com.anotando.anotando.dto;

import jakarta.validation.constraints.*;

public record CadastroRequest(
    @NotBlank(message = "O nome é obrigatório") @Size(max = 100) String nome,
    @NotBlank(message = "O email é obrigatório") @Email(message = "O email deve ser válido") String email,
    @NotBlank(message = "A senha é obrigatória") @Size(min = 8, max = 72, message = "A senha deve ter de 8 a 72 caracteres") String senha) {}

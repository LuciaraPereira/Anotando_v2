package com.anotando.anotando.dto;

import jakarta.validation.constraints.*;

public record NotaRequest(
    @NotBlank(message = "O título é obrigatório!") @Size(max = 255) String title,
    @NotBlank(message = "A descrição é obrigatória!") @Size(max = 5000) String description) {}

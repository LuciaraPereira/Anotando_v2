package com.anotando.anotando.dto;

import com.anotando.anotando.entity.Nota;

public record NotaResponse(Long id, String title, String description) {
    public static NotaResponse de(Nota n) {
        return new NotaResponse(n.getId(), n.getTitle(), n.getDescription());
    }
}

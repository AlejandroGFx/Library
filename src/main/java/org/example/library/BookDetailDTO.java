package org.example.library;

import jakarta.validation.constraints.NotBlank;

import java.util.Set;

public record BookDetailDTO(
        Long id,
        @NotBlank String title,
        @NotBlank String isbn,
        Set<AuthorResumeDTO> authors,
        String publisher) {
}

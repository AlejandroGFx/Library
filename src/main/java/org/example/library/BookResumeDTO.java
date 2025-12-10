package org.example.library;

import jakarta.validation.constraints.NotBlank;

import java.util.Set;

public record BookResumeDTO(
        Long id,
        @NotBlank String title,
        String publisher
) {
}

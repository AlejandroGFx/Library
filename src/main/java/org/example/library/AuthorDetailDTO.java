package org.example.library;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record AuthorDetailDTO(
        Long id,
        @NotBlank
        String firstName,
        @NotBlank
        String lastName,
        @Email
        String email,
        Set<BookResumeDTO> books
) {
}

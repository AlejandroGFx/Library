package org.example.library;

import java.util.LinkedHashSet;
import java.util.Set;

public class BookMapper {

    public static BookResumeDTO bookToBookResumeDTO(Book book) {
        return new BookResumeDTO(
                book.getId(),
                book.getTitle(),
                book.getPublisher()
        );
    }

    public static BookDetailDTO bookToBookDetailDTO(Book book) {
        Set<AuthorResumeDTO> authors = new LinkedHashSet<>(
                book.getAuthors().stream()
                        .map(author -> new AuthorResumeDTO(author.getId(), author.getFirstName(), author.getLastName(), author.getEmail()))
                        .toList()
        );
        return new BookDetailDTO(book.getId(), book.getTitle(),book.getIsbn(), authors, book.getPublisher());
    }
}

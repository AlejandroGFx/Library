package org.example.library;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class AuthorMapper {

    public static AuthorDetailDTO authorToAuthorDetailDTO(Author author) {
        Set<BookResumeDTO> books = new LinkedHashSet<BookResumeDTO>();
                author.getBooks().stream()
                        .map(book -> new BookResumeDTO(book.getId(), book.getTitle(), book.getPublisher()))
                        .forEach(books::add);

        return new AuthorDetailDTO(author.getId(), author.getFirstName(), author.getLastName(), author.getEmail(), books);
    }
}

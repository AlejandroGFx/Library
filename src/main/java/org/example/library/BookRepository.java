package org.example.library;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

interface BookRepository extends JpaRepository<Book, Long> {

    boolean existsByIsbn(String isbn);
    Optional<Book> findByIsbn(String isbn);

    @EntityGraph(attributePaths = {"authors"})
    Optional<Book> findWithAuthorsById(Long id);

    Page<Book> findAll(Pageable pageable);

    /*

    List<Book> findAll();
*/
}

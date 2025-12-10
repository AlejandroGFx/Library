package org.example.library;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

interface AuthorRepository extends JpaRepository<Author, Long> {
    @EntityGraph(attributePaths = "books")
    public List<Author> findByLastName(String lastName);

    @EntityGraph(attributePaths = "books")
    public List<Author> findByEmail(String email);
    @EntityGraph(attributePaths = "books")
    public List<Author> findByFirstName(String firstName);
    @EntityGraph(attributePaths = "books")
    public List<Author> findByFirstNameAndEmail(String firstName, String email);
    @EntityGraph(attributePaths = "books")
    public List<Author> findByFirstNameAndLastName(String firstName, String lastName);
    @EntityGraph(attributePaths = "books")
    public List<Author> findByEmailAndLastName(String email, String lastName);
    @EntityGraph(attributePaths = "books")
    public List<Author> findByFirstNameAndLastNameAndEmail(String firstName, String lastName, String email);

    @EntityGraph(attributePaths = "books")
    Optional<Author> findWithBooksById(Long id);


    @Override
@EntityGraph(attributePaths = "books")
    public List<Author> findAll();
}

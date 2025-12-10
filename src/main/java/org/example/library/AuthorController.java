package org.example.library;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/authors")
class AuthorController {
    private final AuthorRepository authorRepository;
    public AuthorController(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @GetMapping
    public ResponseEntity<List<AuthorDetailDTO>> getAuthors() {
        List<Author> authors = authorRepository.findAll();
        return ResponseEntity.ok(AuthorListMapper.authorListToAuthorDetailDTOList(authors));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorDetailDTO> getAuthor(@PathVariable Long id) {
        Author author = this.authorRepository.findWithBooksById(id)
                .orElseThrow(()-> new RuntimeException("Not Found"));
        return ResponseEntity.ok(AuthorMapper.authorToAuthorDetailDTO(author));
    }

    @PostMapping
    public ResponseEntity<Author> addAuthor(@RequestBody AuthorResumeDTO authorDTO) {
        Author author = new Author();
        author.setFirstName(authorDTO.firstName());
        author.setLastName(authorDTO.lastName());
        author.setEmail(authorDTO.email());
        return ResponseEntity.ok(authorRepository.save(author));
    }

    @PutMapping
    public ResponseEntity<Author> updateAuthor(@RequestBody AuthorResumeDTO authorDTO) {
        if (!this.authorRepository.findById(authorDTO.id()).isPresent()) {
            ResponseEntity.notFound().build();
        }
        Author author = new Author();
        author.setId(authorDTO.id());
        author.setFirstName(authorDTO.firstName());
        author.setLastName(authorDTO.lastName());
        author.setEmail(authorDTO.email());
        return ResponseEntity.ok(authorRepository.save(author));
    }

    @GetMapping("/search")
    public ResponseEntity<List<AuthorDetailDTO>> searchAuthors(@RequestParam(required = false) String firstName, @RequestParam(required = false) String lastName,
                                                      @RequestParam(required = false) String email) {
    if (Objects.nonNull(firstName)){
        if (Objects.nonNull(lastName) && Objects.nonNull(email)){
            List<Author> results = authorRepository.findByFirstNameAndLastNameAndEmail(firstName, lastName, email);
            return ResponseEntity.ok(AuthorListMapper.authorListToAuthorDetailDTOList(results));
        }
        if (Objects.nonNull(lastName)){
            List<Author> results = authorRepository.findByFirstNameAndLastName(firstName, lastName);
            return ResponseEntity.ok(AuthorListMapper.authorListToAuthorDetailDTOList(results));
        }
        if (Objects.nonNull(email)){
            List<Author> results = authorRepository.findByFirstNameAndEmail(firstName, email);
            return ResponseEntity.ok(AuthorListMapper.authorListToAuthorDetailDTOList(results));
        }
        var results = authorRepository.findByFirstName(firstName);
        return ResponseEntity.ok(AuthorListMapper.authorListToAuthorDetailDTOList(results));
    }

    if (Objects.nonNull(lastName)){
        if (Objects.nonNull(email)){
            var results = authorRepository.findByEmailAndLastName(email, lastName);
            return ResponseEntity.ok(AuthorListMapper.authorListToAuthorDetailDTOList(results));
        }
        var results = authorRepository.findByLastName(lastName);
        return ResponseEntity.ok(AuthorListMapper.authorListToAuthorDetailDTOList(results));
    }else if (Objects.nonNull(email)){
        var results = authorRepository.findByEmail(email);
        return ResponseEntity.ok(AuthorListMapper.authorListToAuthorDetailDTOList(results));
    }
    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @DeleteMapping("/{id}")
    public void  deleteAuthor(@PathVariable Long id) {
        this.authorRepository.deleteById(id);
    }
}

package org.example.library;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/books")
class BookController {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    BookController(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }



    @GetMapping
    ResponseEntity<Page<BookResumeDTO>> getAllBooks(Pageable pageable) {
        Page<BookResumeDTO> page = bookRepository.findAll(pageable)
                .map(BookMapper::bookToBookResumeDTO);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    ResponseEntity<BookDetailDTO> getBook(@PathVariable Long id) {
        Book book = bookRepository.findWithAuthorsById(id)
                .orElseThrow(() -> new RuntimeException("Book with id " + id + " not found"));
        return ResponseEntity.ok(BookMapper.bookToBookDetailDTO(book));
    }

    @PostMapping
    ResponseEntity<Book> createBook(@Valid @RequestBody BookDetailDTO bookDTO) {
        if (bookRepository.existsByIsbn(bookDTO.isbn())){
            throw new DuplicateResourceException("Book with ISBN " + bookDTO.isbn() + " already exists");
        }
        Book book = new Book();
        book.setTitle(bookDTO.title());
        book.setIsbn(bookDTO.isbn());
        book.setPublisher(bookDTO.publisher());
        var saved = bookRepository.save(book);
        return ResponseEntity.status(201).body(saved);
    }

    @PutMapping("{bookId}/addAuthor/{authorId}")
    public ResponseEntity<Book> addAuthorToBook(@PathVariable("authorId") Long authorId, @PathVariable("bookId") Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        Author author = this.authorRepository.findById(authorId)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found"));
            book.getAuthors().add(author);
            return ResponseEntity.ok(bookRepository.save(book));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody BookDetailDTO bookDTO) {
        Book book = bookRepository.findWithAuthorsById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book with id " + id + " not found"));
        book.setTitle(bookDTO.title());
        book.setIsbn(bookDTO.isbn());
        book.setPublisher(bookDTO.publisher());
        var saved = bookRepository.save(book);
        return ResponseEntity.status(201).body(saved);
    }


    @DeleteMapping("{bookId}/addAuthor/{authorId}")
    public ResponseEntity<Book> deleteAuthorFromBook(@PathVariable("authorId") Long authorId, @PathVariable("bookId") Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        Author author = this.authorRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("Author not found"));
        book.getAuthors().remove(author);
        return ResponseEntity.ok(bookRepository.save(book));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        if (!bookRepository.existsById(id)) {
            throw new ResourceNotFoundException("Book with id " + id + " not found");
        }
        bookRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

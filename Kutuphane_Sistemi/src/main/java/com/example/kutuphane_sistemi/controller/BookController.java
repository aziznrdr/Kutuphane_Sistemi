package com.example.kutuphane_sistemi.controller;

import com.example.kutuphane_sistemi.dto.BookRequest;
import com.example.kutuphane_sistemi.entity.Book;
import com.example.kutuphane_sistemi.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        return bookService.getBookById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Book> createBook(@Valid @RequestBody BookRequest bookRequest) {
        Book createdBook = bookService.createBook(bookRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBook);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Long id) {
        boolean isDeleted = bookService.deleteBook(id);
        if (isDeleted) {
            return ResponseEntity.ok("Kitap başarıyla silindi.");
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/search")
    public List<Book> searchByAuthor(@RequestParam String author) {
        return bookService.searchBooksByAuthor(author);
    }

    @GetMapping("/borrowed/{status}")
    public List<Book> getByBorrowedStatus(@PathVariable boolean status) {
        return bookService.getBooksByBorrowedStatus(status);
    }


    @PutMapping("/{id}/borrow")
    public ResponseEntity<Book> borrowBook(@PathVariable Long id) {
        return bookService.borrowBook(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PutMapping("/{id}/return")
    public ResponseEntity<Book> returnBook(@PathVariable Long id) {
        return bookService.returnBook(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping("/author/{authorName}")
    public ResponseEntity<String> deleteByAuthor(@PathVariable String authorName) {
        boolean isDeleted = bookService.deleteBooksByAuthor(authorName);
        if (isDeleted) {
            return ResponseEntity.ok(authorName + " isimli yazarın tüm kitapları silindi.");
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @Valid @RequestBody BookRequest bookRequest) {
        Book updatedBook = bookService.updateBook(id, bookRequest);

        if (updatedBook != null) {
            return ResponseEntity.ok(updatedBook);
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/filter")
    public List<Book> filterBooks(@RequestParam String title, @RequestParam boolean borrowed) {
        return bookService.filterBooksByTitleAndBorrowed(title, borrowed);
    }

    @GetMapping("/count")
    public long countBooks(@RequestParam boolean borrowed) {
        return bookService.countBooksByBorrowedStatus(borrowed);
    }

    @GetMapping("/latest")
    public List<Book> getLatestBooks() {
        return bookService.getLatestFiveBooks();
    }


    @GetMapping("/exists")
    public boolean existsBookByTitle(@RequestParam String title) {
        return bookService.existsBookByTitle(title);
    }
}
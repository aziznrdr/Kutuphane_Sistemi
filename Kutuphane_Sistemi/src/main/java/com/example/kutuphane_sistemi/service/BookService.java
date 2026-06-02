package com.example.kutuphane_sistemi.service;

import com.example.kutuphane_sistemi.dto.BookRequest;
import com.example.kutuphane_sistemi.entity.Book;
import com.example.kutuphane_sistemi.repository.BookRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public Book createBook(BookRequest bookRequest) {
        if (bookRepository.existsByIsbn(bookRequest.getIsbn())) {
            throw new RuntimeException("Bu ISBN ile zaten bir kitap kayıtlı!");
        }

        Book book = new Book();
        book.setTitle(bookRequest.getTitle());
        book.setAuthor(bookRequest.getAuthor());
        book.setIsbn(bookRequest.getIsbn());
        book.setPublicationYear(bookRequest.getPublicationYear());

        if (bookRequest.getBorrowed() != null) {
            book.setBorrowed(bookRequest.getBorrowed());
        } else {
            book.setBorrowed(false);
        }

        return bookRepository.save(book);
    }

    public boolean deleteBook(Long id) {
        if (bookRepository.existsById(id)) {
            bookRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Book> getBooksByBorrowedStatus(boolean borrowed) {
        return bookRepository.findByBorrowed(borrowed);
    }

    public List<Book> searchBooksByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }


    public Optional<Book> borrowBook(Long id) {
        Optional<Book> optionalBook = bookRepository.findById(id);

        if (optionalBook.isPresent()) {
            Book book = optionalBook.get();

            if (book.isBorrowed()) {
                throw new RuntimeException("Bu kitap zaten ödünç alınmış!");
            }

            book.setBorrowed(true);
            return Optional.of(bookRepository.save(book));
        }

        return Optional.empty();
    }


    public Optional<Book> returnBook(Long id) {
        Optional<Book> optionalBook = bookRepository.findById(id);

        if (optionalBook.isPresent()) {
            Book book = optionalBook.get();
            book.setBorrowed(false);
            return Optional.of(bookRepository.save(book));
        }

        return Optional.empty();
    }

    public Book updateBook(Long id, BookRequest bookRequest) {
        Optional<Book> optionalBook = bookRepository.findById(id);

        if (optionalBook.isPresent()) {
            Book existingBook = optionalBook.get();

            existingBook.setTitle(bookRequest.getTitle());
            existingBook.setAuthor(bookRequest.getAuthor());
            existingBook.setIsbn(bookRequest.getIsbn());
            existingBook.setPublicationYear(bookRequest.getPublicationYear());

            if (bookRequest.getBorrowed() != null) {
                existingBook.setBorrowed(bookRequest.getBorrowed());
            }

            return bookRepository.save(existingBook);
        }

        return null;
    }

    public List<Book> filterBooksByTitleAndBorrowed(String title, boolean borrowed) {
        return bookRepository.findByTitleContainingIgnoreCaseAndBorrowed(title, borrowed);
    }

    public long countBooksByBorrowedStatus(boolean borrowed) {
        return bookRepository.countByBorrowed(borrowed);
    }

    public List<Book> getLatestFiveBooks() {
        return bookRepository.findTop5ByOrderByIdDesc();
    }


    public boolean deleteBooksByAuthor(String author) {
        List<Book> books = bookRepository.findByAuthorContainingIgnoreCase(author);

        if (books.isEmpty()) {
            return false;
        }

        bookRepository.deleteByAuthorIgnoreCase(author);
        return true;
    }


    public boolean existsBookByTitle(String title) {
        return bookRepository.existsByTitleIgnoreCase(title);
    }
}
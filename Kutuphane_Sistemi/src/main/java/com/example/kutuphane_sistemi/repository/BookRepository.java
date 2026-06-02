package com.example.kutuphane_sistemi.repository;

import com.example.kutuphane_sistemi.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.jpa.repository.Modifying;

public interface BookRepository extends JpaRepository<Book, Long> {


    List<Book> findByBorrowed(boolean borrowed);


    List<Book> findByAuthorContainingIgnoreCase(String author);


    List<Book> findByTitleContainingIgnoreCaseAndBorrowed(String title, boolean borrowed);

    long countByBorrowed(boolean borrowed);

    boolean existsByIsbn(String isbn);

    boolean existsByTitleIgnoreCase(String title);

    @Transactional
    @Modifying
    void deleteByAuthorIgnoreCase(String author);

    List<Book> findTop5ByOrderByIdDesc();
}
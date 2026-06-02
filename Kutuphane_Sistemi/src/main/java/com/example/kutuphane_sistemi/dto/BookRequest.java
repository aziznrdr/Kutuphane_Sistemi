package com.example.kutuphane_sistemi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Min;

public class BookRequest {

    @NotBlank(message = "Başlık boş bırakılamaz.")
    @Size(min = 2, max = 150, message = "Başlık 2 ile 150 karakter arasında olmalıdır.")
    private String title;

    @NotBlank(message = "Yazar boş bırakılamaz.")
    @Size(min = 2, max = 100, message = "Yazar adı 2 ile 100 karakter arasında olmalıdır.")
    private String author;

    @NotBlank(message = "ISBN boş bırakılamaz.")
    @Size(min = 10, max = 13, message = "ISBN numarası 10 ile 13 karakter arasında olmalıdır.")
    private String isbn;

    @Min(value = 1000, message = "Geçersiz yıl.")
    private int publicationYear;

    private Boolean borrowed;


    public BookRequest() {
    }


    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public int getPublicationYear() { return publicationYear; }
    public void setPublicationYear(int publicationYear) { this.publicationYear = publicationYear; }

    public Boolean getBorrowed() { return borrowed; }
    public void setBorrowed(Boolean borrowed) { this.borrowed = borrowed; }
}
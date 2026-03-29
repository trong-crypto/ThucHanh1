package com.example.thuchhanh1.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

@Entity
@Table(name = "book")
public class BookEntity {

    @Id
    @NotBlank(message = "Bookcode không được để trống")
    private String bookcode;

    @Column(name="title")
    @NotBlank(message = "Title không được để trống")
    private String title;

    @Column(name="author")
    @NotBlank(message = "Author không được để trống")
    private String author;

    @Column(name="category")
    @NotBlank(message = "Category không được để trống")
    private String category;

    public String getBookcode() {
        return bookcode;
    }

    public void setBookcode(String bookcode) {
        this.bookcode = bookcode;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
// Getters and Setters
}

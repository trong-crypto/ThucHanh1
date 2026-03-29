package com.example.thuchhanh1.repository;

import com.example.thuchhanh1.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Book;

@Repository
public interface BookRepository extends JpaRepository<BookEntity, String> {
    boolean existsByBookcode(String bookcode);
}
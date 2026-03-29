package com.example.thuchhanh1.controller;

import com.example.thuchhanh1.entity.BookEntity;
import com.example.thuchhanh1.repository.BookRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;



@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    @GetMapping("/add")
    public String showAddForm(Model model, HttpSession session) {
        if (!model.containsAttribute("book")) {
            model.addAttribute("book", new BookEntity());
        }

        String lastCategory = (String) session.getAttribute("selectedCategory");
        model.addAttribute("lastCategory", lastCategory);
        return "add-book";
    }

    @PostMapping("/preview")
    public String previewBook(@Valid @ModelAttribute("book") BookEntity book,
                              BindingResult result,
                              HttpSession session,
                              Model model) {
        if (result.hasErrors()) return "add-book";

        if (bookRepository.existsByBookcode(book.getBookcode())) {
            result.rejectValue("bookcode", "error.book", "Bookcode đã tồn tại");
            return "add-book";
        }

        session.setAttribute("selectedCategory", book.getCategory());
        return "confirm-book";
    }

    @PostMapping("/save")
    public String saveBook(@ModelAttribute BookEntity book) {
        bookRepository.save(book);
        return "redirect:/books/add";
    }
}
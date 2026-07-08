package com.bookStore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.bookStore.entity.Author;
import com.bookStore.service.AuthorService;

@Controller
public class AuthorController {

    @Autowired
    private AuthorService service;

    @GetMapping("/author_register")
    public String authorRegister() {
        return "author";
    }

    @PostMapping("/saveAuthor")
    public String saveAuthor(@ModelAttribute Author author) {

        service.saveAuthor(author);

        return "redirect:/author_register";
    }
}

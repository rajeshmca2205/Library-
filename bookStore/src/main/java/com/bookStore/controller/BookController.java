package com.bookStore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.bookStore.entity.Author;
import com.bookStore.entity.Book;
import com.bookStore.entity.Member;
import com.bookStore.entity.MyBookList;
import com.bookStore.repository.AuthorRepository;
import com.bookStore.service.BookService;
import com.bookStore.service.MemberService;
import com.bookStore.service.MyBookListService;

import java.util.*;

@Controller
public class BookController {
	
	@Autowired
	private BookService service;
	@Autowired
	private MemberService menservice;
	
	@Autowired
	private MyBookListService myBookService;
	@Autowired
	private AuthorRepository authorRepository;
	@GetMapping("/")
	public String home() {
		return "home";
	}
	
	@GetMapping("/book_register")
	public String bookRegister(Model model) {
		
	    model.addAttribute("book", new Book());

	    model.addAttribute("authors", authorRepository.findAll());

		return "bookRegister";
	}
	
	@GetMapping("/member_register")
	public String memberRegister(Model model) {
		
	    model.addAttribute("book", new Book());

	    model.addAttribute("authors", authorRepository.findAll());

		return "memberRegister";
	}
	
	@GetMapping("/available_books")
	public ModelAndView getAllBook() {
		List<Book>list=service.getAllBook();
//		ModelAndView m=new ModelAndView();
//		m.setViewName("bookList");
//		m.addObject("book",list);
		return new ModelAndView("bookList","book",list);
	}
	
	@PostMapping("/save")
	public String addBook(@ModelAttribute Book b) {



	    // Get Author from database
	    Author author = authorRepository.findById(1)
	            .orElseThrow(() -> new RuntimeException("Author not found"));

	    
	    service.save(b);

	    return "redirect:/available_books";
	}
	
	@PostMapping("/savemember")
	public String addmember(@ModelAttribute Member m) {

	    
		menservice.saveAuthor(m);

	    return "redirect:/available_books";
	}
	@GetMapping("/my_books")
	public String getMyBooks(Model model)
	{
		List<MyBookList>list=myBookService.getAllMyBooks();
		model.addAttribute("book",list);
		return "myBooks";
	}
	@RequestMapping("/mylist/{id}")
	public String getMyList(@PathVariable("id") Long id) {
		Book b=service.getBookById(id);
		MyBookList mb=new MyBookList(b.getId(),b.getTitle(),b.getAuthor());
		myBookService.saveMyBooks(mb);
		return "redirect:/my_books";
	}
	
	@RequestMapping("/editBook/{id}")
	public String editBook(@PathVariable("id") Long id,Model model) {
		Book b=service.getBookById(id);
		model.addAttribute("book",b);
		return "bookEdit";
	}
	@RequestMapping("/deleteBook/{id}")
	public String deleteBook(@PathVariable("id")Long id) {
		service.deleteById(id);
		return "redirect:/available_books";
	}
	
}

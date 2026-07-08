package com.bookStore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookStore.DTO.BorrowRequest;
import com.bookStore.entity.Loan;
import com.bookStore.service.LoanService;

@RestController
@RequestMapping("/loans")
public class LoanController {
	@Autowired
    private LoanService loanService;

    @PostMapping
    public Loan borrowBook(@RequestBody BorrowRequest request){

        Loan loan = loanService.borrowBook(request);

        return loan;
    }

    @PutMapping("/{id}/return")
    public Loan returnBook(@PathVariable Long id){

        Loan loan = loanService.returnBook(id);

        return loan;
    }
}

package com.bookStore.service;


import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookStore.DTO.BorrowRequest;
import com.bookStore.entity.Book;
import com.bookStore.entity.Loan;
import com.bookStore.entity.Loan.LoanStatus;
import com.bookStore.entity.Member;
import com.bookStore.entity.Member.MembershipStatus;
import com.bookStore.repository.BookRepository;
import com.bookStore.repository.LoanRepository;
import com.bookStore.repository.MemberRepository;

@Service
public class LoanService {


    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private MemberRepository memberRepository;

    public Loan borrowBook(BorrowRequest request) {

        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found"));

        Member member = memberRepository.findById(request.getMemberId())
                .orElseThrow(() -> new RuntimeException("Member not found"));

        if(member.getMembershipStatus() == MembershipStatus.SUSPENDED) {
            throw new RuntimeException("Member is suspended");
        }

        if(book.getAvailableCopies() <= 0) {
            throw new RuntimeException("Book not available");
        }

        Loan loan = new Loan();

        loan.setBook(book);
        loan.setMember(member);
        loan.setBorrowDate(LocalDate.now());
        loan.setDueDate(LocalDate.now().plusDays(14));
        loan.setStatus(LoanStatus.BORROWED);

        book.setAvailableCopies(book.getAvailableCopies()-1);

        bookRepository.save(book);

        return loanRepository.save(loan);
    }

    public Loan returnBook(Long loanId) {

        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        if(loan.getStatus() == LoanStatus.RETURNED) {
            throw new RuntimeException("Book already returned");
        }

        loan.setReturnDate(LocalDate.now());
        loan.setStatus(LoanStatus.RETURNED);

        Book book = loan.getBook();

        book.setAvailableCopies(book.getAvailableCopies()+1);

        bookRepository.save(book);

        return loanRepository.save(loan);
    }
    
    
    
}

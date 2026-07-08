package com.bookStore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookStore.entity.Loan;

public interface LoanRepository extends JpaRepository<Loan, Long>{

}

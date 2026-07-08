package com.bookStore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookStore.entity.Author;

public interface AuthorRepository extends JpaRepository<Author, Integer>{

}

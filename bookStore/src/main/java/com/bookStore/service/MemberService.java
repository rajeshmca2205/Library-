package com.bookStore.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookStore.entity.Author;
import com.bookStore.entity.Member;
import com.bookStore.repository.AuthorRepository;
import com.bookStore.repository.MemberRepository;

@Service
public class MemberService {
	
	@Autowired
    private MemberRepository repository;

    public void saveAuthor(Member member) {
        repository.save(member);
    }

}

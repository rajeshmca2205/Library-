package com.bookStore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookStore.entity.Member;

public interface MemberRepository extends JpaRepository<Member, Long>{

}

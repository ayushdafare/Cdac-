package com.sunbeam.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sunbeam.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long>{
	
}

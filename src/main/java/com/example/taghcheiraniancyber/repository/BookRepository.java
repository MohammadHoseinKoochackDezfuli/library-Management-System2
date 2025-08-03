package com.example.taghcheiraniancyber.repository;

import com.example.taghcheiraniancyber.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book,Integer> {
    List<Book> findTop10ByImageNotNull();
}

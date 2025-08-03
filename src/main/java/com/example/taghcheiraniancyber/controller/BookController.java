package com.example.taghcheiraniancyber.controller;

import com.example.taghcheiraniancyber.dto.BookDto;
import com.example.taghcheiraniancyber.model.Book;
import com.example.taghcheiraniancyber.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {
    @Autowired
    private BookService bookService;

    @PostMapping("/save")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public void save(@RequestBody BookDto bookDto)
    {
        bookService.saveBook(BookDto.convertBookDtoToBook(bookDto));
    }
    @GetMapping("/list")
    public List<Book> list()
    {
        return bookService.getAllBooks();
    }
    @GetMapping("/top10book")
    public List<Book> top10Book()
    {
        return bookService.top10Book();
    }
    @GetMapping("/findById")
    public BookDto findById(@RequestParam int id)
    {
        Book book=bookService.getBook(id);
        BookDto.convertBookToBookDto(book);
        return BookDto.convertBookToBookDto(book);
    }
    @GetMapping("/deleteBook")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public void deleteBook(@RequestParam int id)
    {
        bookService.deleteBook(id);
    }
    @GetMapping("/admin")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public String admin()
    {
        return "admin";
    }
    @GetMapping("/user")
    @PreAuthorize("hasAnyRole('USER')")
    public String user()
    {
        return "user";
    }
}

package com.example.taghcheiraniancyber.dto;

import com.example.taghcheiraniancyber.model.Book;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

public class BookDto {

    private int id;
    private String title;
    private String author;
    private String description;
    private int price;
    private int count;
    private String image;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;
    private LocalDateTime localDateTime;

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public void setLocalDateTime(LocalDateTime localDateTime) {
        this.localDateTime = localDateTime;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
    }

    public String getImage() {
        return image;
    }

    public void setPublishDate(LocalDateTime publishDate)
    {
        //this.publishDate=publishDate;
    }
    public void setImage(String image) {
        this.image = image;
    }
    public static Book convertBookDtoToBook(BookDto bookDto)
    {
        Book book=new Book();
        book.setTitle(bookDto.getTitle());
        book.setAuthor(bookDto.getAuthor());
        book.setDescription(bookDto.getDescription());
        book.setPrice(bookDto.getPrice());
        book.setCount(bookDto.getCount());
        book.setImage(bookDto.getImage());
        return book;
    }
    public static BookDto convertBookToBookDto(Book book)
    {
        BookDto bookDto=new BookDto();
        bookDto.setTitle(book.getTitle());
        bookDto.setAuthor(book.getAuthor());
        bookDto.setDescription(book.getDescription());
        bookDto.setPrice(book.getPrice());
        bookDto.setCount(book.getCount());
        bookDto.setImage(book.getImage());
        bookDto.setLocalDateTime(book.getCreateAt());
        return bookDto;
    }
}

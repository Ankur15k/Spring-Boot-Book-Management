package com.api.book.bootrestbook.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
@Table(name="books")
public class Book {

    @Id
    @Column(name="book_id")
    private int id;

    private String title;
    @OneToOne(cascade=CascadeType.ALL)
    @JsonManagedReference
    private Author author;

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author=" + author +
                '}';
    }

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

    public void setAuthor(Author author) {
        this.author = author;
    }

    public Book(int id, Author author, String title) {
        this.id = id;
        this.author = author;
        this.title = title;
    }

    public Book() {
    }

    public Author getAuthor() {
        return author;
    }




}

package com.api.book.bootrestbook.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class Author {


    @Id
    private int authorId;
    @Column(name="first_name")
    private String firstName;
    private String lastName;
    private String language;

    @OneToOne(mappedBy = "author")
    @JsonBackReference
    private Book book;

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public int getAuthorId() {
        return authorId;
    }

    public Author() {
    }

    public void setAuthorId(int authorId) {
        this.authorId = authorId;
    }


    public Author(int authorId, Book book, String language, String lastName, String firstName) {
        this.authorId = authorId;
        this.book = book;
        this.language = language;
        this.lastName = lastName;
        this.firstName = firstName;
    }

    public Author(String lastName, String firstName, int authorId, String language) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.authorId = authorId;
        this.language = language;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    @Override
    public String toString() {
        return "Author{" +
                "authorId=" + authorId +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", language='" + language + '\'' +
                '}';
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
}

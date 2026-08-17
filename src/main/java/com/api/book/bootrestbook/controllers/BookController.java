package com.api.book.bootrestbook.controllers;


import com.api.book.bootrestbook.entities.Book;
import com.api.book.bootrestbook.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController  // Automatically contains the repsonse body @ResponseBody during GET but didnt contains the @RequestBody
public class BookController {

        @Autowired
        private BookService bookService;


        //Get all books handler
//    @RequestMapping(value="/books", method= RequestMethod.GET)
    @GetMapping("/books") // binds method get and  requestMapping
    public ResponseEntity<List<Book>> getBooks(){
//        Book book = new Book();
//        book.setId(12342);
//        book.setTitle("java Complete reference");
//        book.setAuthor("Jack");

        List<Book> list = this.bookService.getAllBooks();
        if(list.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok().body(list);
    }

    //Single book handler
    @GetMapping("/books/{id}")
    public ResponseEntity<Book> getBook(@PathVariable("id") int id){
        Book book = this.bookService.getBookById(id);
        if(book == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok().body(book);
    }

    //New book handler
    @PostMapping("/books")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        try {
            Book b = bookService.addBook(book);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(b);

        } catch (Exception e) {
            e.printStackTrace();   // IMPORTANT while debugging

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }

    //Delete book handler
    @DeleteMapping("/books/{bookId}")
    public ResponseEntity<Void> deleteBook(@PathVariable("bookId") int bookId){
         try{
         this.bookService.deleteBookById(bookId);
        System.out.println("Delete Book Success: ");
        return  ResponseEntity.noContent().build();
         }catch(Exception e){
             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
         }
    }

    //Updating the book handler
    @PutMapping("/books/{bookId}")
    public ResponseEntity<Book> updateBook(@PathVariable("bookId") int bookId,@RequestBody Book book){
        try{
            Book book1 =this.bookService.updateBook(book,bookId);
             return ResponseEntity.ok().body(book1);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

}

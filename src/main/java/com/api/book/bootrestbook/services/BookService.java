package com.api.book.bootrestbook.services;

import com.api.book.bootrestbook.dao.BookRepository;
import com.api.book.bootrestbook.entities.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    public  List<Book> getAllBooks() {
        List<Book> list = (List<Book>) this.bookRepository.findAll();
        return list;
    }

    public  Book getBookById(int id) {
        Book b =null;
        try{

       b = this.bookRepository.findById(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return b;
    }

    //Adding the book
    public Book addBook(Book book){
       Book result= this.bookRepository.save(book);
       return result;
    }

    public void deleteBookById(int id){
        this.bookRepository.deleteById(id);
    }

    public Book updateBook(Book book,int id){
        book.setId(id);
       return this.bookRepository.save(book);
    }
       }




//}@Component
//public class BookService {
//
//    private static List<Book> list = new ArrayList<>();
//
//    static {
//        list.add(new Book(12,"java complete reference","jack"));
//        list.add(new Book(13,"java first to java","Ankur"));
//        list.add(new Book(14,"Things in java","Nishant"));
//    }
//
//    public  List<Book> getAllBooks() {
//        return list;
//    }
//
//    public  Book getBookById(int id) {
//        for (Book book : list) {
//            if (book.getId() == id) {
//                return book;
//
//            }
//        }
//        return null;
//    }
//
//    //Adding the book
//    public void addBook(Book book){
//        list.add(book);
//    }
//
//    public void deleteBookById(int id){
//        Book book1=null;
//        for(Book book : list) {
//            if (book.getId() == id) {
//                book1=book;
//                break;
//            }
//        }
//               list.remove(book1);
//    }
//
//    public void updateBook(Book book,int id){
//       list= list.stream().map(b->{
//            if(b.getId()==id){
//                b.setTitle(book.getTitle());
//                b.setAuthor(book.getAuthor());
//            }
//            return b;
//        }).collect(Collectors.toList());
//    }
//}

package com.example.BookApplication.Service;

import com.example.BookApplication.Entity.Book;
import com.example.BookApplication.Repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookService {
    BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }



    public Book addBook(Book book){
       return bookRepository.save(book);
    }

    public Optional<Book> getBookByid(Integer id)
    {
        return bookRepository.findById(id);
    }
}

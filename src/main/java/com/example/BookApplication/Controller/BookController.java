package com.example.BookApplication.Controller;
import com.example.BookApplication.Entity.Book;
import com.example.BookApplication.Service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.* ;

import java.util.Optional;


@RestController
@RequestMapping("/book/v1/")
public class BookController {

    BookService bookService ;
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }
    @PostMapping("/add")
    public ResponseEntity<Book> AddBook(@RequestBody Book book)
    {
            Book savedBook = bookService.addBook(book);
            return ResponseEntity.ok(savedBook);
    }

    @GetMapping("/{id}")
    public Optional<Book> getBookByid(@PathVariable("id") Integer id)
    {
       return bookService.getBookByid(id);
    }

}

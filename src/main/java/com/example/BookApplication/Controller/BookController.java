package com.example.BookApplication.Controller;
import com.example.BookApplication.Entity.Book;
import com.example.BookApplication.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.* ;


@RestController
@RequestMapping("/book/v1/")
public class BookController {

    BookService bookService ;
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }
    @PostMapping("/")
    public ResponseEntity<Book> AddBook(@RequestBody Book book)
    {
            Book savedBook = bookService.addBook(book);
            return ResponseEntity.ok(savedBook);
    }
}

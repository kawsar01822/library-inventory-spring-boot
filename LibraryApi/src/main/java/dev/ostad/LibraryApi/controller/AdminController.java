package dev.ostad.LibraryApi.controller;

import dev.ostad.LibraryApi.model.Book;
import dev.ostad.LibraryApi.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final BookService bookService;

    @GetMapping("/{userId}")
    public ResponseEntity<List<Book>> getUserBooks(@PathVariable Long userId) {
        return bookService.findBookByUserId(userId);
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return bookService.getAllBooks();
    }

    @DeleteMapping
    public ResponseEntity<String> deleteBooks(@PathVariable Long bookId) {
        return bookService.deleteBookById(bookId);
    }
}

package dev.ostad.LibraryApi.controller;

import dev.ostad.LibraryApi.model.Book;
import dev.ostad.LibraryApi.service.BookService;
import dev.ostad.LibraryApi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;
    private final UserService userService;

    @GetMapping
    public List<Book> getAll(Authentication auth) {
        return bookService.getAll(auth);
    }

    @PostMapping()
    public Book create(Authentication auth, @RequestBody Book book) {
        return bookService.create(auth, book);
    }

    @PutMapping()
    public Book update(Authentication auth, @RequestBody Book book) {
        return bookService.update(auth, book);
    }

    @DeleteMapping("/{id}")
    public void delete(Authentication auth, @PathVariable Long id) {
        bookService.delete(auth, id);
    }
}

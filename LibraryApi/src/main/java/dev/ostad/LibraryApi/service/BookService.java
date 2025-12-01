package dev.ostad.LibraryApi.service;

import dev.ostad.LibraryApi.model.Book;
import dev.ostad.LibraryApi.repository.BookRepository;
import dev.ostad.LibraryApi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    // USER ACCESS

    public List<Book> getAll(Authentication auth) {
        //String username = SecurityContextHolder.getContext().getAuthentication().getName();
        String username = auth.getName();
        Long uid = userRepository.findUserByUsername(username)
                .map(u -> u.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        return bookRepository.findBookByUserId(uid);
    }

    public Book create(Authentication auth, Book book) {
        String username = auth.getName();
        Long uid = userRepository.findUserByUsername(username)
                .map(u -> u.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        book.setUserId(uid);
        return bookRepository.save(book);
    }

    public Book update(Authentication auth, Book book) {
        String username = auth.getName();
        Long uid = userRepository.findUserByUsername(username)
                .map(u -> u.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        book.setUserId(uid);

        Book bookToUpdate = bookRepository.findById(book.getId())
                .orElseThrow(() -> new RuntimeException("Bok not found"));

        if(!bookToUpdate.getUserId().equals(uid)){
            throw new RuntimeException("You Can't modify someone else's book");
        }

        if(book.getTitle() != null){
            bookToUpdate.setTitle(book.getTitle());
        }

        if(book.getAuthor() != null){
            bookToUpdate.setAuthor(book.getAuthor());
        }

        if(book.getAvailableCopies() != null){
            bookToUpdate.setAvailableCopies(book.getAvailableCopies());
        }

        return bookRepository.save(bookToUpdate);
    }

    public void delete(Authentication auth, Long id) {
        String username = auth.getName();
        Long uid = userRepository.findUserByUsername(username)
                .map(u -> u.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Book bookToDelete = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if(!bookToDelete.getUserId().equals(uid)){
            throw new RuntimeException("You Can't delete someone else's book");
        }

        bookRepository.deleteById(id);
    }

    // ADMIN ACCESS

    public ResponseEntity<List<Book>> findBookByUserId(Long userId) {
        return ResponseEntity.ok(
                bookRepository.findBookByUserId(userId)
        );
    }

    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookRepository.findAll());
    }

    public ResponseEntity<String> deleteBookById(Long bookId) {
        bookRepository.deleteById(bookId);
        return ResponseEntity.ok("Book deleted successfully");
    }
}

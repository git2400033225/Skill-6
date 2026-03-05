package com.example.demo.controller;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import com.example.demo.model.Book;

@RestController
public class LibraryController {

    private List<Book> bookList = new ArrayList<>();

    // 2. Welcome
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System!";
    }

    // 3. Count
    @GetMapping("/count")
    public int count() {
        return 100;
    }

    // 4. Price
    @GetMapping("/price")
    public double price() {
        return 499.99;
    }

    // 5. Get all book titles
    @GetMapping("/books")
    public List<String> books() {
        List<String> titles = new ArrayList<>();
        titles.add("Spring Boot");
        titles.add("Java Programming");
        titles.add("Microservices");
        return titles;
    }

    // 6. Get book by id
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Details of Book ID: " + id;
    }

    // 7. Search book
    @GetMapping("/search")
    public String search(@RequestParam String title) {
        return "Searching for book titled: " + title;
    }

    // 8. Author path variable
    @GetMapping("/author/{name}")
    public String author(@PathVariable String name) {
        return "Books written by Author: " + name;
    }

    // 9. Add book (POST)
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully!";
    }

    // 10. View all added books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}
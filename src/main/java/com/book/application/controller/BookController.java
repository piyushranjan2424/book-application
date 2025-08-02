package com.book.application.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.book.application.dto.BookRequest;
import com.book.application.dto.BookResponse;
import com.book.application.service.impl.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/books")
public class BookController {

	@Autowired
	private BookService bookService;

	// Create a single book
	@PostMapping
	public ResponseEntity<String> createBook(@Valid @RequestBody BookRequest request) {
		boolean created = bookService.createBook(request);
		if (created)
			return new ResponseEntity<>("BOOK CREATED SUCCESSFULLY!", HttpStatus.CREATED);
		return new ResponseEntity<>("FAILED TO CREATE BOOK!", HttpStatus.INTERNAL_SERVER_ERROR);
	}

	// Get all books
	@GetMapping
	public ResponseEntity<List<BookResponse>> getAllBooks() {
		List<BookResponse> books = bookService.getAllBooks();
		return ResponseEntity.ok(books);
	}

	// Get book by ID
	@GetMapping("/{id}")
	public ResponseEntity<BookResponse> getBookById(@PathVariable Long id) {
		return ResponseEntity.ok(bookService.getBookById(id));
	}

	// Update book by ID
	@PutMapping("/{id}")
	public ResponseEntity<String> updateBook(@PathVariable Long id, @Valid @RequestBody BookRequest request) {
		boolean updated = bookService.updateBook(id, request);
		if (updated)
			return new ResponseEntity<>("BOOK UPDATED SUCCESSFULLY!", HttpStatus.OK);
		return new ResponseEntity<>("BOOK NOT FOUND!", HttpStatus.NOT_FOUND);
	}

	// Delete book by ID
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteBook(@PathVariable Long id) {
		try {
			bookService.deleteBook(id);
			return new ResponseEntity<>("BOOK DELETED SUCCESSFULLY!", HttpStatus.NO_CONTENT);
		} catch (Exception e) {
			return new ResponseEntity<>("BOOK NOT FOUND!", HttpStatus.NOT_FOUND);
		}
	}

	// Search books by title
	@GetMapping("/search")
	public ResponseEntity<List<BookResponse>> searchBooksByTitle(@RequestParam String title) {
		return ResponseEntity.ok(bookService.searchBooksByTitle(title));
	}
}

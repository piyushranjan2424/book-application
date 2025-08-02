package com.book.application.service.impl;

import java.util.List;

import com.book.application.dto.BookRequest;
import com.book.application.dto.BookResponse;

public interface BookService {
	List<BookResponse> getAllBooks();

	BookResponse getBookById(Long id);

	boolean createBook(BookRequest request);

	boolean updateBook(Long id, BookRequest request);

	void deleteBook(Long id);

	List<BookResponse> searchBooksByTitle(String title);

	boolean createBooksBulk(List<BookRequest> requests);
}

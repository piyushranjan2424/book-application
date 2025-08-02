package com.book.application.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.book.application.dto.BookDtoMapper;
import com.book.application.dto.BookRequest;
import com.book.application.dto.BookResponse;
import com.book.application.entities.Book;
import com.book.application.exception.BookNotFoundException;
import com.book.application.repo.BookRepository;

@Service
public class BookServiceImpl implements BookService {

	private final BookRepository bookRepo;

	@Autowired
	private BookDtoMapper bookDtoMapper;

	public BookServiceImpl(BookRepository bookRepo) {
		this.bookRepo = bookRepo;
	}

	@Override
	public List<BookResponse> getAllBooks() {
		List<Book> books = bookRepo.findAll();
		return bookDtoMapper.mapBooksToDto(books);
	}

	@Override
	public BookResponse getBookById(Long id) {
		Book book = bookRepo.findById(id).orElseThrow(() -> new BookNotFoundException(id));
		return bookDtoMapper.mapSingleBookToDto(book);
	}

	@Override
	public boolean createBook(BookRequest request) {
		Book book = bookDtoMapper.mapRequestToEntity(request);
		bookRepo.save(book);
		return true;
	}

	@Override
	public boolean updateBook(Long id, BookRequest request) {
		Book existingBook = bookRepo.findById(id).orElseThrow(() -> new BookNotFoundException(id));

		// Update fields from request
		existingBook.setTitle(request.getTitle());
		existingBook.setAuthor(request.getAuthor());
		existingBook.setPublicationYear(request.getPublicationYear());
		existingBook.setIsbn(request.getIsbn());

		bookRepo.save(existingBook);
		return true;
	}

	@Override
	public void deleteBook(Long id) {
		if (!bookRepo.existsById(id)) {
			throw new BookNotFoundException(id);
		}
		bookRepo.deleteById(id);
	}

	@Override
	public List<BookResponse> searchBooksByTitle(String title) {
		List<Book> books = bookRepo.findByTitleContainingIgnoreCase(title);
		return bookDtoMapper.mapBooksToDto(books);
	}

	@Override
	public boolean createBooksBulk(List<BookRequest> requests) {
		try {
			for (BookRequest request : requests) {
				Book book = bookDtoMapper.mapRequestToEntity(request);
				bookRepo.save(book);
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace(); // Consider using logger
			return false;
		}
	}
}

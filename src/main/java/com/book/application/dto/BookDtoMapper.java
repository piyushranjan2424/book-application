package com.book.application.dto;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.book.application.entities.Book;

@Component
public class BookDtoMapper {

	public BookResponse mapSingleBookToDto(Book book) {
		BookResponse dto = new BookResponse();
		dto.setId(book.getId());
		dto.setTitle(book.getTitle());
		dto.setAuthor(book.getAuthor());
		dto.setPublicationYear(book.getPublicationYear());
		dto.setIsbn(book.getIsbn());
		return dto;
	}

	public List<BookResponse> mapBooksToDto(List<Book> books) {
		return books.stream()
				.map(this::mapSingleBookToDto)
				.collect(Collectors.toList());
	}

	public Book mapRequestToEntity(BookRequest request) {
		Book book = new Book();
		book.setTitle(request.getTitle());
		book.setAuthor(request.getAuthor());
		book.setPublicationYear(request.getPublicationYear());
		book.setIsbn(request.getIsbn());
		return book;
	}
}

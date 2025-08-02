package com.book.application.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookRequest {
	@NotBlank
	private String title;
	@NotBlank
	private String author;
	@Min(1500)
	private int publicationYear;
	@NotBlank
	private String isbn;
}

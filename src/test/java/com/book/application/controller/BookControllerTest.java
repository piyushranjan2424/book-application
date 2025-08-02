package com.book.application.controller;

import com.book.application.dto.BookRequest;
import com.book.application.dto.BookResponse;
import com.book.application.service.impl.BookService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
public class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookService bookService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateBook_Success() throws Exception {
        BookRequest request = new BookRequest("Book A", "Author A", 2022, "ISBN123");

        when(bookService.createBook(any(BookRequest.class))).thenReturn(true);

        mockMvc.perform(post("/api/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(content().string("BOOK CREATED SUCCESSFULLY!"));
    }

    @Test
    void testGetAllBooks() throws Exception {
        List<BookResponse> books = List.of(
                new BookResponse(1L, "Title1", "Author1", 2021, "ISBN1"),
                new BookResponse(2L, "Title2", "Author2", 2022, "ISBN2")
        );

        when(bookService.getAllBooks()).thenReturn(books);

        mockMvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2));
    }

    @Test
    void testGetBookById() throws Exception {
        BookResponse response = new BookResponse(1L, "Title1", "Author1", 2022, "ISBN123");

        when(bookService.getBookById(1L)).thenReturn(response);

        mockMvc.perform(get("/api/books/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Title1"));
    }

    @Test
    void testUpdateBook_Success() throws Exception {
        BookRequest request = new BookRequest("Updated", "Updated Author", 2023, "ISBN456");

        when(bookService.updateBook(eq(1L), any(BookRequest.class))).thenReturn(true);

        mockMvc.perform(put("/api/books/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().string("BOOK UPDATED SUCCESSFULLY!"));
    }

    @Test
    void testUpdateBook_NotFound() throws Exception {
        BookRequest request = new BookRequest("Updated", "Updated Author", 2023, "ISBN456");

        when(bookService.updateBook(eq(99L), any(BookRequest.class))).thenReturn(false);

        mockMvc.perform(put("/api/books/99")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound())
                .andExpect(content().string("BOOK NOT FOUND!"));
    }

    @Test
    void testDeleteBook_Success() throws Exception {
        doNothing().when(bookService).deleteBook(1L);

        mockMvc.perform(delete("/api/books/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void testDeleteBook_NotFound() throws Exception {
        doThrow(new RuntimeException("BOOK NOT FOUND")).when(bookService).deleteBook(99L);

        mockMvc.perform(delete("/api/books/99"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("BOOK NOT FOUND!"));
    }

    @Test
    void testSearchBooksByTitle() throws Exception {
        List<BookResponse> results = List.of(
                new BookResponse(1L, "Spring in Action", "Author", 2021, "ISBN101")
        );

        when(bookService.searchBooksByTitle("Spring")).thenReturn(results);

        mockMvc.perform(get("/api/books/search")
                .param("title", "Spring"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].title").value("Spring in Action"));
    }
}

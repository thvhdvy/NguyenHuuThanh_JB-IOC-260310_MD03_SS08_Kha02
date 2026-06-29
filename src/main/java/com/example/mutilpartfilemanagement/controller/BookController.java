package com.example.mutilpartfilemanagement.controller;

import com.example.mutilpartfilemanagement.model.dto.request.BookCreateDTO;
import com.example.mutilpartfilemanagement.model.dto.request.BookUpdateStockDTO;
import com.example.mutilpartfilemanagement.model.dto.response.ApiResponse;
import com.example.mutilpartfilemanagement.model.dto.response.BookResponse;
import com.example.mutilpartfilemanagement.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
@Validated
public class BookController {

    private final BookService bookService;

    @PostMapping("/upload")
    public ResponseEntity<ApiResponse<BookResponse>> createBook(@Valid @ModelAttribute BookCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true, "Book created", bookService.createBook(dto)));
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<ApiResponse<BookResponse>> updateStock(@PathVariable Long id, @Valid @RequestBody BookUpdateStockDTO dto) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Book's stock updated", bookService.updateStock(id, dto)));
    }
}

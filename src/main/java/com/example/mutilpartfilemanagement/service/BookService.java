package com.example.mutilpartfilemanagement.service;


import com.example.mutilpartfilemanagement.model.dto.request.BookCreateDTO;
import com.example.mutilpartfilemanagement.model.dto.request.BookUpdateStockDTO;
import com.example.mutilpartfilemanagement.model.dto.response.BookResponse;
import jakarta.validation.Valid;

public interface BookService {
    BookResponse createBook(BookCreateDTO dto);

    BookResponse updateStock(Long id, @Valid BookUpdateStockDTO dto);
}

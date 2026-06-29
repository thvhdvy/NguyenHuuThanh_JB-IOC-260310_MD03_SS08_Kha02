package com.example.mutilpartfilemanagement.service.impl;

import com.example.mutilpartfilemanagement.exception.ResourceNotFoundException;
import com.example.mutilpartfilemanagement.model.dto.request.BookCreateDTO;
import com.example.mutilpartfilemanagement.model.dto.request.BookUpdateStockDTO;
import com.example.mutilpartfilemanagement.model.dto.response.BookResponse;
import com.example.mutilpartfilemanagement.model.entity.Book;
import com.example.mutilpartfilemanagement.repository.BookRepository;
import com.example.mutilpartfilemanagement.service.BookService;
import com.example.mutilpartfilemanagement.service.FileStorageService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class BookServiceImpl implements BookService {
    private final FileStorageService fileStorageService;
    private final BookRepository bookRepository;

    public BookServiceImpl(FileStorageService fileStorageService,  BookRepository bookRepository) {
        this.fileStorageService = fileStorageService;
        this.bookRepository = bookRepository;
    }

    @Override
    public BookResponse createBook(BookCreateDTO dto) {

        String fileName = fileStorageService.store(dto.getCoverImage());

        Book book = Book.builder()
                .title(dto.getTitle())
                .author(dto.getAuthor())
                .stock(dto.getStock())
                .coverUrl(fileName)
                .build();

        Book savedBook = bookRepository.save(book);
        return new BookResponse(savedBook.getId(), savedBook.getTitle(), savedBook.getAuthor(), savedBook.getStock(), savedBook.getCoverUrl());
    }

    @Override
    public BookResponse updateStock(Long id, BookUpdateStockDTO dto) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        book.setStock(dto.getStock());
        Book savedBook = bookRepository.save(book);
        return new BookResponse(savedBook.getId(), savedBook.getTitle(), savedBook.getAuthor(), savedBook.getStock(), savedBook.getCoverUrl());
    }
}

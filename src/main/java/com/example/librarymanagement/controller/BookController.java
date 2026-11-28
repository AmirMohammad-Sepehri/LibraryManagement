package com.example.librarymanagement.controller;

import com.example.librarymanagement.dto.*;
import com.example.librarymanagement.entity.Book;
import com.example.librarymanagement.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;
    private final MessageSource messageSource;

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse> getBook(@PathVariable Long id) {
        Book book = bookService.findById(id);
        return ResponseEntity.ok(BaseResponse.success(new BookResponse(book.getTitle(),book.getAuthor(),book.getIsbn(),book.getPublishYear(),book.isAvailable()),messageSource.getMessage("book.fetched", null,
                LocaleContextHolder.getLocale())));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BaseResponse> createBook(@Valid @RequestBody BookCreateRequest request) {
        Book book = bookService.save(new Book(request.title(), request.author(), request.isbn(), request.publishYear(), true, false));
        return ResponseEntity.ok(BaseResponse.success(messageSource.getMessage("book.created", new Object[]{book.getTitle(), book.getIsbn()},
                LocaleContextHolder.getLocale())));
    }

    @PutMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BaseResponse> updateBook(@Valid  @RequestBody BookUpdateRequest request) {
        Book updated = bookService.update(new Book(request.title(), request.author(), null, request.publishYear(), true, false),
                request.id());
        return ResponseEntity.ok(BaseResponse.success(messageSource.getMessage("book.updated", new Object[]{updated.getIsbn()},
                LocaleContextHolder.getLocale())));
    }

    @DeleteMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BaseResponse> deleteBook(@Valid @RequestBody BookDeleteRequest request) {
        bookService.deleteById(request.id());
        return ResponseEntity.ok(BaseResponse.success(messageSource.getMessage("book.deleted", null,
                LocaleContextHolder.getLocale())));
    }

    @PostMapping("/search")
    public ResponseEntity<BaseResponse<PageResponse>> searchBooks(@Valid @RequestBody(required = false) BookSearchRequest request) {
        if (request == null){
            request = new BookSearchRequest(null, null, null, null, null, null, null);
        }
        return ResponseEntity.ok(BaseResponse.success(bookService.searchBooks(request), messageSource.getMessage("book.fetched", null,
                LocaleContextHolder.getLocale())));
    }


}

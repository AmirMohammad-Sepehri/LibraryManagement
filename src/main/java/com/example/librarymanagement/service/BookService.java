package com.example.librarymanagement.service;

import com.example.librarymanagement.dto.BaseResponse;
import com.example.librarymanagement.dto.BookSearchRequest;
import com.example.librarymanagement.dto.PageResponse;
import com.example.librarymanagement.entity.Book;

public interface BookService extends BaseService<Book,Long>{
    PageResponse searchBooks(BookSearchRequest request);

    boolean isAvailable(Long bookId);
}

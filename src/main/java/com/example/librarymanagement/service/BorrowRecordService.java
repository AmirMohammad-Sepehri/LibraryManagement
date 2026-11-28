package com.example.librarymanagement.service;

import com.example.librarymanagement.dto.BorrowResponse;
import com.example.librarymanagement.entity.BorrowRecord;

import java.util.List;

public interface BorrowRecordService extends BaseService<BorrowRecord,Long> {
    void borrowBook(Long userId, Long bookId);

    List<BorrowResponse> getBorrowedBooks(Long userId);

    void returnBook(Long userId, Long bookId);
}

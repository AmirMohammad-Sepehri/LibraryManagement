package com.example.librarymanagement.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record BorrowResponse(
    Long bookId,
    String title,
    String author,
    Long isbn,
    LocalDate publishYear,
    LocalDateTime borrowDate,
    LocalDateTime returnDate
) {
}

package com.example.librarymanagement.dto;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record BookSearchRequest(
        String title,
        String author,
        @Positive(message = "Publish year must be positive")
        Integer publishYear,

        Boolean isAvailable,

        @PositiveOrZero(message = "Page number cannot be negative")
        Integer page,

        @Positive(message = "Page size must be greater than zero")
        Integer size,

        String sort
) {
    public BookSearchRequest {
        if (page == null) page = 0;
        if (size == null) size = 10;
        if (sort == null) sort = "asc";
    }
}

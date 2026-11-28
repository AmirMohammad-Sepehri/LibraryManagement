package com.example.librarymanagement.dto;

import jakarta.validation.constraints.NotNull;

public record returnRequest(
        @NotNull(message = "Book ID is required")
        Long bookId
) {
}

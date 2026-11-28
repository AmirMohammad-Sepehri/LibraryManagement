package com.example.librarymanagement.dto;

import jakarta.validation.constraints.NotNull;

public record BookDeleteRequest(
        @NotNull(message = "Book ID is required")
        Long id
) {
}

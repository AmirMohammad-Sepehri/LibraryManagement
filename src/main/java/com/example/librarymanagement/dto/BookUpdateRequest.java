package com.example.librarymanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record BookUpdateRequest(
        @NotNull(message = "Book ID is required")
        Long id,

        @NotBlank(message = "Title is required")
        String title,

        @NotBlank(message = "Author is required")
        String author,

        @NotNull(message = "Publish year is required")
        @PastOrPresent(message = "Publish year cannot be in the future")
        LocalDate publishYear
) {}

package com.example.librarymanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;
public record BookCreateRequest(
        @NotBlank(message = "Title is required")
        String title,

        @NotBlank(message = "Author is required")
        String author,

        @NotNull(message = "ISBN is required")
        @Positive(message = "ISBN must be positive")
        Long isbn,

        @NotNull(message = "Publish year is required")
        @PastOrPresent(message = "Publish year cannot be in the future")
        LocalDate publishYear
) {}
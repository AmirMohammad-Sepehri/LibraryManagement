package com.example.librarymanagement.dto;

import java.time.LocalDate;

public record BookCreateUpdateRequest(
        String title,
        String author,
        Long isbn,
        LocalDate publishYear
) {
}

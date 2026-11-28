package com.example.librarymanagement.dto;

import java.time.LocalDate;

public record BookResponse(String title, String author, Long isbn, LocalDate publishYear, boolean available) {
}

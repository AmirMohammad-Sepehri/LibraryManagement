package com.example.librarymanagement.entity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
@Entity
@Table(name = "books")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Book extends BaseModel<Long> {
    @Column(nullable = false)
    private String title;
    @Column(nullable = false)
    private String author;
    @Column(nullable = false , unique = true)
    private Long isbn;
    @Column(name = "publish_year",nullable = false)
    private LocalDate publishYear;
    private boolean isAvailable;
    private boolean isDeleted;
}

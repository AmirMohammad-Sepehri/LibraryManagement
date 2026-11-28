package com.example.librarymanagement.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
@Entity
@Table(name = "borrow_records")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BorrowRecord extends BaseModel<Long>{

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    @Column(name = "borrow_date", nullable = false)
    private LocalDateTime borrowDate;
    @Column(name = "return_date")
    private LocalDateTime returnDate;
    private boolean isReturned = false;
}

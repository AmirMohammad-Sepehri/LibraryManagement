package com.example.librarymanagement.service.impl;

import com.example.librarymanagement.dto.BorrowResponse;
import com.example.librarymanagement.entity.Book;
import com.example.librarymanagement.entity.BorrowRecord;
import com.example.librarymanagement.entity.User;
import com.example.librarymanagement.excetion.BookHaveNotBorrowedYetException;
import com.example.librarymanagement.excetion.BookIsBorrowedException;
import com.example.librarymanagement.excetion.BorrowLimitReachedException;
import com.example.librarymanagement.repository.BorrowRecordRepository;
import com.example.librarymanagement.service.BookService;
import com.example.librarymanagement.service.BorrowRecordService;
import com.example.librarymanagement.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BorrowRecordServiceImpl extends BaseServiceImpl<BorrowRecord, Long, BorrowRecordRepository> implements BorrowRecordService {
    private final BookService bookService;
    private final UserService userService;

    public BorrowRecordServiceImpl(BorrowRecordRepository repository, BookService bookService, UserService userService) {
        super(repository);
        this.bookService = bookService;
        this.userService = userService;
    }

    @Override
    @Transactional
    public void borrowBook(Long userId, Long bookId) {
        long hasBorrowed = repository.countByUser_IdAndIsReturned(userId, false);
        if (hasBorrowed > 2) {
            throw new BorrowLimitReachedException();
        }
        if (!bookService.isAvailable(bookId)) {
            throw new BookIsBorrowedException();
        }
        User user = userService.findById(userId);
        Book book = bookService.findById(bookId);
        book.setAvailable(false);
        repository.save(new BorrowRecord(book, user, LocalDateTime.now(), LocalDateTime.now().plusWeeks(2), false));
    }

    @Override
    public List<BorrowResponse> getBorrowedBooks(Long userId) {
        List<BorrowRecord> allByUserId = repository.findAllByUser_IdAndIsReturned(userId, false);
        return allByUserId.stream().map(br -> new BorrowResponse(
                br.getBook().getId(),
                br.getBook().getTitle(),
                br.getBook().getAuthor(),
                br.getBook().getIsbn(),
                br.getBook().getPublishYear(),
                br.getBorrowDate(),
                br.getReturnDate()
        )).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void returnBook(Long userId, Long bookId) {
        List<BorrowRecord> borrowActive = repository.findAllByUser_IdAndIsReturned(userId, false);
        BorrowRecord borrowRecord = borrowActive.stream()
                .filter(b -> b.getBook().getId().equals(bookId))
                .findFirst()
                .orElseThrow(BookHaveNotBorrowedYetException::new);
        borrowRecord.setReturned(true);
        borrowRecord.getBook().setAvailable(true);
    }
}

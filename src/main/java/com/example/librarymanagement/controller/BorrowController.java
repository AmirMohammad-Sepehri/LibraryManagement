package com.example.librarymanagement.controller;

import com.example.librarymanagement.config.CustomUser;
import com.example.librarymanagement.dto.BaseResponse;
import com.example.librarymanagement.dto.BorrowRequest;
import com.example.librarymanagement.dto.BorrowResponse;
import com.example.librarymanagement.dto.returnRequest;
import com.example.librarymanagement.service.BorrowRecordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class BorrowController {
    private final BorrowRecordService borrowRecordService;
    private final MessageSource messageSource;

    @PostMapping("/borrow")
    @PreAuthorize("hasAnyRole('USER')")
    public ResponseEntity<BaseResponse> borrowBook(@Valid @RequestBody BorrowRequest request, @AuthenticationPrincipal CustomUser user) {
        borrowRecordService.borrowBook(user.getId(), request.bookId());
        return ResponseEntity.ok(BaseResponse.success(messageSource.getMessage("book.borrowed", new Object[]{request.bookId(),user.getUsername()}, LocaleContextHolder.getLocale())));
    }

    @GetMapping("/borrow")
    @PreAuthorize("hasAnyRole('USER')")
    public ResponseEntity<BaseResponse<List<BorrowResponse>>> getBorrowedBooks(@AuthenticationPrincipal CustomUser user) {
        List<BorrowResponse> borrowResponseList = borrowRecordService.getBorrowedBooks(user.getId());
        return ResponseEntity.ok(BaseResponse.success(borrowResponseList,messageSource.getMessage("book.borrowed.fetched",null , LocaleContextHolder.getLocale())));
    }

    @PostMapping("/return")
    @PreAuthorize("hasAnyRole('USER')")
    public ResponseEntity<BaseResponse> returnBook(@Valid @RequestBody returnRequest request, @AuthenticationPrincipal CustomUser user) {
        borrowRecordService.returnBook(user.getId(), request.bookId());
        return ResponseEntity.ok(BaseResponse.success(messageSource.getMessage("book.returned", new Object[]{request.bookId(),user.getUsername()}, LocaleContextHolder.getLocale())));
    }
}

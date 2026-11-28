package com.example.librarymanagement.excetion;

import com.example.librarymanagement.dto.BaseResponse;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {
    private final MessageSource messageSource;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<BaseResponse> handleValidationExceptions(MethodArgumentNotValidException ex) {
        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(" | "));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(BaseResponse.error(HttpStatus.BAD_REQUEST.value(), errorMessage));
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<BaseResponse> entityNotFoundException(EntityNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(BaseResponse.error(HttpStatus.NOT_FOUND.value(), ex.getMessage()));
    }

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<BaseResponse<Void>> usernameNotFoundException(UsernameNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(BaseResponse.error(HttpStatus.NOT_FOUND.value(), ex.getMessage()));
    }

    @ExceptionHandler(BorrowLimitReachedException.class)
    public ResponseEntity<BaseResponse<Void>> borrowLimitReachedException(BorrowLimitReachedException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(BaseResponse.error(HttpStatus.BAD_REQUEST.value(), messageSource.getMessage("book.limit.reached", null,
                LocaleContextHolder.getLocale())));
    }

    @ExceptionHandler(BookIsBorrowedException.class)
    public ResponseEntity<BaseResponse<Void>> bookIsBorrowedException(BookIsBorrowedException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(BaseResponse.error(HttpStatus.BAD_REQUEST.value(), messageSource.getMessage("book.has.borrowed", null,
                LocaleContextHolder.getLocale())));
    }

    @ExceptionHandler(BookHaveNotBorrowedYetException.class)
    public ResponseEntity<BaseResponse<Void>> bookHaveNotBorrowedYetException(BookHaveNotBorrowedYetException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(BaseResponse.error(HttpStatus.BAD_REQUEST.value(), messageSource.getMessage("book.have.not.borrowed", null,
                LocaleContextHolder.getLocale())));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<BaseResponse<Void>> handleIllegalArgumentException(IllegalArgumentException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(BaseResponse.error(HttpStatus.NOT_FOUND.value(), ex.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<BaseResponse> handleGlobalException(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(BaseResponse.error(HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getMessage()));
    }
}

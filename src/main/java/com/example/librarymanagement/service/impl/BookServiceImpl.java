package com.example.librarymanagement.service.impl;

import com.example.librarymanagement.dto.BookResponse;
import com.example.librarymanagement.dto.BookSearchRequest;
import com.example.librarymanagement.dto.PageResponse;
import com.example.librarymanagement.entity.Book;
import com.example.librarymanagement.excetion.BookIsBorrowedException;
import com.example.librarymanagement.repository.BookRepository;
import com.example.librarymanagement.service.BookService;
import com.example.librarymanagement.service.specification.BookSpecification;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookServiceImpl extends BaseServiceImpl<Book, Long, BookRepository> implements BookService {
    private final MessageSource messageSource;

    public BookServiceImpl(BookRepository repository, MessageSource messageSource) {
        super(repository);
        this.messageSource = messageSource;
    }

    @Override
    @Transactional
    public Book preUpdate(Book entity, Long id) {
        Book book = repository.findById(id).orElseThrow(() -> new UsernameNotFoundException(messageSource.getMessage("book.not.found", new Object[]{id},
                LocaleContextHolder.getLocale())));
        book.setTitle(entity.getTitle());
        book.setAuthor(entity.getAuthor());
        book.setPublishYear(entity.getPublishYear());
        return book;
    }


    @Override
    @Transactional
    public void deleteById(Long id) {
        Book book = repository.findById(id).orElseThrow(() -> new IllegalArgumentException(
                messageSource.getMessage("book.not.found", new Object[]{id}, LocaleContextHolder.getLocale())
        ));
        if (!book.isAvailable()) throw new BookIsBorrowedException();
        book.setDeleted(true);
    }

    @Override
    public PageResponse<BookResponse> searchBooks(BookSearchRequest request) {
        Sort sort = request.sort().equalsIgnoreCase("asc") ? Sort.by("title").ascending() : Sort.by("title").descending();
        PageRequest pageable = PageRequest.of(request.page(), request.size(), sort);
        Specification<Book> spec = BookSpecification.filterBooks(
                request.title(),
                request.author(),
                request.publishYear(),
                request.isAvailable()
        );
        Page<Book> bookPage = repository.findAll(spec, pageable);
        List<BookResponse> list = bookPage.stream().map(book -> new BookResponse(book.getTitle(), book.getAuthor(), book.getIsbn(), book.getPublishYear(), book.isAvailable()))
                .toList();
        return new PageResponse<>(
                list,
                pageable.getPageNumber(),
                pageable.getPageSize(),
                bookPage.getTotalElements(),
                bookPage.getTotalPages(),
                bookPage.isLast());
    }

    @Override
    public boolean isAvailable(Long bookId) {
        Book book = repository.findById(bookId).orElseThrow(() -> new IllegalArgumentException(
                messageSource.getMessage("book.not.found", new Object[]{bookId}, LocaleContextHolder.getLocale())));
        return book.isAvailable();
    }
}

package com.example.librarymanagement.repository;

import com.example.librarymanagement.entity.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
    long countByUser_IdAndIsReturned(Long userId, boolean isReturned);
    List<BorrowRecord> findAllByUser_IdAndIsReturned(Long userId, boolean isReturned);
}

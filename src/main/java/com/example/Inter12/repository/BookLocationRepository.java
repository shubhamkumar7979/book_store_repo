package com.example.Inter12.repository;

import com.example.Inter12.entity.BookLocation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookLocationRepository extends JpaRepository<BookLocation, Long> {
    List<BookLocation> findByBook_IdAndQuantityGreaterThan(Long bookId, int quantity);
}
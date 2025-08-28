package com.example.Inter12.service;

import com.example.Inter12.dto.BookResponseDTO;
import com.example.Inter12.dto.LocationDTO;
import com.example.Inter12.entity.Book;
import com.example.Inter12.entity.BookLocation;
import com.example.Inter12.entity.Location;
import com.example.Inter12.repository.BookLocationRepository;
import com.example.Inter12.repository.BookRepository;
import com.example.Inter12.repository.LocationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class InventoryService {

    private final BookRepository bookRepository;
    private final LocationRepository locationRepository;
    private final BookLocationRepository bookLocationRepository;

    public InventoryService(BookRepository bookRepository, LocationRepository locationRepository, BookLocationRepository bookLocationRepository) {
        this.bookRepository = bookRepository;
        this.locationRepository = locationRepository;
        this.bookLocationRepository = bookLocationRepository;
    }

    public void addBookToLocation(Long bookId, Integer locationId, int qty) {
        Book book = bookRepository.findById(bookId).orElseThrow();
        Location location = locationRepository.findById(locationId).orElseThrow();

        BookLocation bl = new BookLocation();
        bl.setBook(book);
        bl.setLocation(location);
        bl.setQuantity(qty);

        bookLocationRepository.save(bl);
    }

    public BookResponseDTO getBookDetails(Long bookId) {
        Book book = bookRepository.findById(bookId).orElseThrow();
        List<BookLocation> entries = bookLocationRepository.findByBook_IdAndQuantityGreaterThan(bookId, 0);

        BookResponseDTO dto = new BookResponseDTO();
        dto.setId(book.getId());
        dto.setName(book.getName());

        List<LocationDTO> locationDTOs = entries.stream().map(entry -> {
            LocationDTO loc = new LocationDTO();
            loc.setId(entry.getLocation().getId());
            loc.setName(entry.getLocation().getName());
            loc.setAvailableQty(entry.getQuantity());
            return loc;
        }).toList();

        dto.setLocations(locationDTOs);
        return dto;
    }
}


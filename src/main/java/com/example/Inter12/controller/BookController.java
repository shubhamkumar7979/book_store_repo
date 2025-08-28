package com.example.Inter12.controller;

import com.example.Inter12.dto.BookResponseDTO;
import com.example.Inter12.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private InventoryService service;

    @PostMapping("/{bookId}/locations/{locationId}")
    public ResponseEntity<String> addBookToLocation(
            @PathVariable Long bookId,
            @PathVariable Integer locationId,
            @RequestParam int qty) {
        service.addBookToLocation(bookId, locationId, qty);
        return ResponseEntity.ok("Book added to location with quantity: " + qty);
    }

    @GetMapping("/{bookId}")
    public ResponseEntity<BookResponseDTO> getBookDetails(@PathVariable Long bookId) {
        return ResponseEntity.ok(service.getBookDetails(bookId));
    }
}

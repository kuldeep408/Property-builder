package com.example.PropertyBuilder.controller;

import com.example.PropertyBuilder.dto.AddBookmarkRequest;
import com.example.PropertyBuilder.dto.BookmarkResponse;
import com.example.PropertyBuilder.service.BookmarkService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/bookmarks")
@RequiredArgsConstructor
public class BookmarkController {

    private final BookmarkService bookmarkService;

    // Add bookmark
    @PostMapping("/{propertyId}")
    public ResponseEntity<Void> addBookmark(
            @PathVariable Long propertyId,
            @RequestBody AddBookmarkRequest request) {

        Long userId = request.getUserId();
        bookmarkService.addBookmark(userId, propertyId);
        return ResponseEntity.ok().build();
    }

    // Delete bookmark
    @DeleteMapping("/{propertyId}")
    public ResponseEntity<Void> removeBookmark(
            @PathVariable Long propertyId,
            @RequestParam Long userId) {  

        bookmarkService.removeBookmark(userId, propertyId);
        return ResponseEntity.noContent().build();
    }

    // List bookmarks
    @GetMapping
    public ResponseEntity<Page<BookmarkResponse>> listBookmarks(
            @RequestParam Long userId,
            @PageableDefault(size = 10) Pageable pageable) {

        Page<BookmarkResponse> bookmarks = bookmarkService.listBookmarks(userId, pageable);
        return ResponseEntity.ok(bookmarks);
    }
}

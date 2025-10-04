package com.example.PropertyBuilder.service;

import com.example.PropertyBuilder.dto.BookmarkResponse;
import com.example.PropertyBuilder.model.Bookmark;
import com.example.PropertyBuilder.model.Property;
import com.example.PropertyBuilder.model.User;
import com.example.PropertyBuilder.repo.BookmarkRepository;
import com.example.PropertyBuilder.repo.PropertyRepository;
import com.example.PropertyBuilder.repo.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class BookmarkService {

    private final BookmarkRepository bookmarkRepository;
    private final UserRepository userRepository;
    private final PropertyRepository propertyRepository;

    // Add bookmark
    @Transactional
    public void addBookmark(Long userId, Long propertyId) {
        if (bookmarkRepository.findByUserIdAndPropertyId(userId, propertyId).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Property already bookmarked.");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Property not found."));

        Bookmark bookmark = new Bookmark(user, property);
        bookmarkRepository.save(bookmark);
    }

    // Delete bookmark
    @Transactional
    public void removeBookmark(Long userId, Long propertyId) {
        bookmarkRepository.deleteByUserIdAndPropertyId(userId, propertyId);
    }

    // List bookmarks
    public Page<BookmarkResponse> listBookmarks(Long userId, Pageable pageable) {
        Page<Bookmark> bookmarkPage = bookmarkRepository.findByUserIdWithProperty(userId, pageable);
        return bookmarkPage.map(bookmark ->
                new BookmarkResponse(
                        bookmark.getProperty().getId(),
                        bookmark.getProperty().getTitle(),
                        bookmark.getProperty().getCity(),
                        bookmark.getProperty().getPrice().doubleValue(),
                        bookmark.getBookmarkedAt()
                ));
    }
}

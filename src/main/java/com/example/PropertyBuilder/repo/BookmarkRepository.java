package com.example.PropertyBuilder.repo;

import com.example.PropertyBuilder.model.Bookmark;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import java.util.Optional;

public interface BookmarkRepository extends JpaRepository<Bookmark, Long> {

    Optional<Bookmark> findByUserIdAndPropertyId(Long userId, Long propertyId);

    @Modifying
    @Query("DELETE FROM Bookmark b WHERE b.user.id = :userId AND b.property.id = :propertyId")
    int deleteByUserIdAndPropertyId(Long userId, Long propertyId);

    @Query("SELECT b FROM Bookmark b JOIN FETCH b.property p WHERE b.user.id = :userId")
    Page<Bookmark> findByUserIdWithProperty(Long userId, Pageable pageable);
}

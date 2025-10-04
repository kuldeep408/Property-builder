package com.example.PropertyBuilder.dto;

import java.time.Instant;

public record BookmarkResponse(
        Long propertyId,
        String title,
        String city,
        Double price,
        Instant bookmarkedAt
) {}

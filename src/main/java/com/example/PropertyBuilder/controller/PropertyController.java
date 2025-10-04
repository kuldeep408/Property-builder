package com.example.PropertyBuilder.controller;

import com.example.PropertyBuilder.dto.PropertyRequest;
import com.example.PropertyBuilder.model.Property;
import com.example.PropertyBuilder.service.JwtService;
import com.example.PropertyBuilder.service.PropertyService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/v1/properties")
public class PropertyController {

    private final PropertyService propertyService;
    private final JwtService jwtService;

    public PropertyController(PropertyService propertyService, JwtService jwtService) {
        this.propertyService = propertyService;
        this.jwtService = jwtService;
    }

    @PostMapping
    public ResponseEntity<?> createProperty(
            @Valid @RequestBody PropertyRequest request,
            @RequestHeader(value = "Authorization", required = false) String authHeader) {

        Long ownerId = extractUserIdFromHeader(authHeader);
        if (ownerId == null)
            return new ResponseEntity<>("Unauthorized", HttpStatus.UNAUTHORIZED);

        Property createdProperty = propertyService.createProperty(request, ownerId);
        return new ResponseEntity<>(createdProperty, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Property>> getAllProperties() {

        List<Property> properties = propertyService.getAllProperties();
        return ResponseEntity.ok(properties);
    }

    @GetMapping("/filter")
    public ResponseEntity<Page<Property>> getFilteredProperties(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) String city,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "minPrice") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        Page<Property> properties = propertyService.getPropertiesFilteredAndSorted(
                type, minPrice, maxPrice, city, page, size, sortBy, direction);
        return ResponseEntity.ok(properties);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Property> getPropertyById(@PathVariable Long id) {
        Property property = propertyService.getPropertyById(id);
        return ResponseEntity.ok(property);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProperty(
            @PathVariable Long id,
            @Valid @RequestBody PropertyRequest request,
            @RequestHeader(value = "Authorization", required = false) String authHeader) {

        Long userId = extractUserIdFromHeader(authHeader);
        if (userId == null)
            return new ResponseEntity<>("Unauthorized", HttpStatus.UNAUTHORIZED);

        Property updatedProperty = propertyService.updateProperty(id, request, userId);
        return ResponseEntity.ok(updatedProperty);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProperty(
            @PathVariable Long id,
            @RequestHeader(value = "Authorization", required = false) String authHeader) {

        Long userId = extractUserIdFromHeader(authHeader);
        if (userId == null)
            return new ResponseEntity<>("Unauthorized", HttpStatus.UNAUTHORIZED);

        Property deletedProperty = propertyService.deleteProperty(id, userId);
        if (deletedProperty == null) {
            return new ResponseEntity<>("Property not found or not authorized", HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>("Property Deleted Successfully", HttpStatus.OK);
    }

    private Long extractUserIdFromHeader(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer "))
            return null;

        String token = authHeader.substring(7);
        try {
            return jwtService.extractUserId(token);
        } catch (Exception e) {
            return null;
        }
    }
}

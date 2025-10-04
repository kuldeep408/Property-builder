package com.example.PropertyBuilder.service;

import com.example.PropertyBuilder.dto.PropertyRequest;
import com.example.PropertyBuilder.exceptions.PropertyNotFoundException;
import com.example.PropertyBuilder.model.Property;
import com.example.PropertyBuilder.model.User;
import com.example.PropertyBuilder.repo.PropertyRepository;
import com.example.PropertyBuilder.spec.PropertySpecification;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

import jakarta.transaction.Transactional;

@Service
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final UserService userService;

    @Autowired
    public PropertyService(PropertyRepository propertyRepository, UserService userService) {
        this.propertyRepository = propertyRepository;
        this.userService = userService;
    }

    // add property
    @Transactional
    public Property createProperty(PropertyRequest request, Long ownerId) {
        User owner = userService.getUserProfileById(ownerId);

        Property property = new Property(
                request.getTitle(),
                request.getDescription(),
                request.getType(),
                request.getMinPrice(),
                request.getMaxPrice(),
                request.getCity(),
                owner);

        return propertyRepository.save(property);
    }

    // all properties
    public List<Property> getAllProperties() {
        return propertyRepository.findAll();
    }

    // filtered properties
    public Page<Property> getPropertiesFilteredAndSorted(
            String type,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            String city,
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort sort = Sort.by(sortBy);
        sort = direction.equalsIgnoreCase("desc") ? sort.descending() : sort.ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return propertyRepository.findAll(
                PropertySpecification.filterBy(type, minPrice, maxPrice, city),
                pageable);
    }

    public Property getPropertyById(Long id) {
        return propertyRepository.findById(id)
                .orElseThrow(() -> new PropertyNotFoundException("Property with ID " + id + " not found."));
    }

    // update property
    @Transactional
    public Property updateProperty(Long propertyId, PropertyRequest request, Long authenticatedUserId) {
        Property property = getPropertyById(propertyId);

        if (!Objects.equals(property.getOwner().getId(), authenticatedUserId)) {
            throw new SecurityException("Access Denied: You do not own this property.");
        }

        property.setTitle(request.getTitle());
        property.setDescription(request.getDescription());
        property.setType(request.getType());
        property.setMinPrice(request.getMinPrice());
        property.setMaxPrice(request.getMaxPrice());
        property.setCity(request.getCity());

        return propertyRepository.save(property);
    }

    // delete property
    @Transactional
    public Property deleteProperty(Long propertyId, Long authenticatedUserId) {
        Property property = getPropertyById(propertyId);

        if (!Objects.equals(property.getOwner().getId(), authenticatedUserId)) {
            throw new SecurityException("Access Denied: You do not own this property.");
        }

        propertyRepository.delete(property);
        return property;
    }

}
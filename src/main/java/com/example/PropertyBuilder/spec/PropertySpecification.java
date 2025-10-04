package com.example.PropertyBuilder.spec;

import com.example.PropertyBuilder.model.Property;
import org.springframework.data.jpa.domain.Specification;
import java.math.BigDecimal;

public class PropertySpecification {

    public static Specification<Property> filterBy(
            String type,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            String city) {

        return (root, query, cb) -> {
            var predicates = cb.conjunction();

            if (type != null && !type.isEmpty()) {
                predicates = cb.and(predicates, cb.equal(root.get("type"), type));
            }
            if (minPrice != null) {
                predicates = cb.and(predicates, cb.greaterThanOrEqualTo(root.get("minPrice"), minPrice));
            }
            if (maxPrice != null) {
                predicates = cb.and(predicates, cb.lessThanOrEqualTo(root.get("maxPrice"), maxPrice));
            }
            if (city != null && !city.isEmpty()) {
                predicates = cb.and(predicates, cb.equal(root.get("city"), city));
            }
            return predicates;
        };
    }
}

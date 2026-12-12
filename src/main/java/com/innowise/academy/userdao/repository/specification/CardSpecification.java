package com.innowise.academy.userdao.repository.specification;

import com.innowise.academy.userdao.model.entity.CardEntity;
import org.springframework.data.jpa.domain.Specification;

public class CardSpecification {

    public static Specification<CardEntity> hasFirstName(String firstName) {
        return (root, criteriaQuery, criteriaBuilder) -> {
            if ( firstName == null || firstName.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.like(root.get("user").get("firstName"), firstName);
        };
    }

    public static Specification<CardEntity> hasSurname ( String surname) {
        return( root, query, criteriaBuilder) -> {
            if (surname == null|| surname.isBlank()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("user").get("surname"), surname);
        };
    }

}

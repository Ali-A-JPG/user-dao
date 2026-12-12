package com.innowise.academy.userdao.repository.specification;

import com.innowise.academy.userdao.model.entity.UserEntity;
import org.springframework.data.jpa.domain.Specification;

public class UserSpecification {
    public static Specification<UserEntity> hasFirstName(String firstName){
        return (root, query, criteriaBuilder) -> {
            if (firstName==null || firstName.isBlank()){
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("firstName"), firstName);

        };

    }
    public static Specification<UserEntity> hasSurname (String surname){
        return (root, query, criteriaBuilder) ->{
            if (surname==null || surname.isBlank()){
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("surname"), surname);
        };
    }

}

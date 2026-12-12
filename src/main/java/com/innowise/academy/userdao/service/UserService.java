package com.innowise.academy.userdao.service;

import com.innowise.academy.userdao.model.entity.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {

    UserEntity createUser(String firstName, String password);
    Page<UserEntity> getAllUsers(String firstName, String surname, Pageable pageable);
    UserEntity getUserById (Long id);
    UserEntity UpdatedUser(Long id, String firstName, String surname);
    void updateActiveStatus(Long id, boolean active);

}

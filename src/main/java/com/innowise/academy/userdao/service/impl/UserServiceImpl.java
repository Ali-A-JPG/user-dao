package com.innowise.academy.userdao.service.impl;

import com.innowise.academy.userdao.exception.ResourceNotFoundException;
import com.innowise.academy.userdao.model.entity.UserEntity;
import com.innowise.academy.userdao.repository.UserRepository;
import com.innowise.academy.userdao.repository.specification.UserSpecification;
import com.innowise.academy.userdao.service.UserService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;

    }

    @Override
    public Page<UserEntity> getAllUsers(String firstName, String surname, Pageable pageable) {
        Specification<UserEntity> specification =
                UserSpecification.hasFirstName(firstName).and(UserSpecification.hasSurname(surname));
        return userRepository.findAll(specification, pageable);
    }

    @Override
    @Transactional
    public UserEntity createUser(String firstName, String surname){
        UserEntity user = new UserEntity(firstName, surname);
        return userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public UserEntity getUserById( Long Id){
        return userRepository.findById(Id).orElseThrow(()-> new ResourceNotFoundException("User not found with id: " + Id));
    }

    @Override
    @Transactional
    public UserEntity UpdatedUser(Long Id, String firstName, String surname){
        UserEntity user = getUserById(Id);
        user.setFirstName(firstName);
        user.setSurname(surname);
        return user;
    }

    @Override
    @Transactional
    public void updateActiveStatus(Long id, boolean active){
        int affectedRows = userRepository.updatedActiveStatus(id, active);
        if (affectedRows == 0) {
            throw new ResourceNotFoundException("User not found with id: " + id);
        }
    }
}

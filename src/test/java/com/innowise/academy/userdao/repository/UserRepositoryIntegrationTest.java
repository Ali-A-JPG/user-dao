package com.innowise.academy.userdao.repository;


import com.innowise.academy.userdao.model.entity.UserEntity;
import com.innowise.academy.userdao.repository.specification.UserSpecification;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class UserRepositoryIntegrationTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void shouldCreateAndRetrieveUser() {
        UserEntity user = new UserEntity("Max", "Test");

        userRepository.saveAndFlush(user);
        assertNotNull( user.getId());

        entityManager.clear();

        UserEntity result = userRepository.findById(user.getId())
                .orElseThrow();

        assertEquals("Max", result.getFirstName());
        assertEquals("Test", result.getSurname());
        assertTrue(result.isActive());
    }

    @Test
    void shouldFilterUsersWithPagination() {
        userRepository.save(new UserEntity("Max", "Test"));
        userRepository.save(new UserEntity("Max", "Test"));
        userRepository.save(new UserEntity("Anna", "Test"));

        Page<UserEntity> result = userRepository.findAll(
                UserSpecification.hasFirstName("Max")
                        .and(UserSpecification.hasSurname("Test")),
                PageRequest.of(0, 1, Sort.by("id")));

        assertEquals(2L, result.getTotalElements());
        assertEquals(2, result.getTotalPages());
        assertEquals(1, result.getContent().size());
        assertEquals("Max", result.getContent().get(0).getFirstName());
    }

    @Test
    void shouldDeactivateAndActivateUser() {
        UserEntity user = userRepository.saveAndFlush(
                new UserEntity("Max", "Test"));

        userRepository.updatedActiveStatus(user.getId(), false);

        UserEntity deactivated = userRepository.findById(user.getId())
                .orElseThrow();

        assertFalse(deactivated.isActive());

        userRepository.updatedActiveStatus(user.getId(), true);

        UserEntity activated = userRepository.findById(user.getId())
                .orElseThrow();

        assertTrue(activated.isActive());
    }
}
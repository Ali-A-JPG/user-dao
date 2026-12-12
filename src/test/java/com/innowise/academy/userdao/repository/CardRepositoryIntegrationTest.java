package com.innowise.academy.userdao.repository;

import com.innowise.academy.userdao.model.entity.CardEntity;
import com.innowise.academy.userdao.model.entity.UserEntity;
import com.innowise.academy.userdao.repository.specification.CardSpecification;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class CardRepositoryIntegrationTest {

    @Autowired
    private CardRepository cardRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void shouldCreateAndRetrieveCard() {
        UserEntity user = new UserEntity("Max", "Test");
        CardEntity card = user.addCard("TEST-001");

        userRepository.saveAndFlush(user);

        assertNotNull(card.getId());

        entityManager.clear();

        CardEntity result = cardRepository.findById(card.getId())
                .orElseThrow();

        assertEquals("TEST-001", result.getCardNumber());
        assertEquals(user.getId(), result.getUser().getId());
        assertTrue(result.isActive());
    }

    @Test
    void shouldFindAndCountCardsByUserId() {
        UserEntity user = new UserEntity("Max", "Test");
        user.addCard("TEST-001");
        user.addCard("TEST-002");

        userRepository.saveAndFlush(user);

        UserEntity otherUser = new UserEntity("Anna", "Test");
        otherUser.addCard("TEST-003");

        userRepository.saveAndFlush(otherUser);

        List<CardEntity> cards =
                cardRepository.findAllByUserId(user.getId());

        assertEquals(2, cards.size());
        assertEquals(2L, cardRepository.countByUserId(user.getId()));
    }

    @Test
    void shouldFilterCardsWithPagination() {
        UserEntity user = new UserEntity("Max", "Test");
        user.addCard("TEST-001");
        user.addCard("TEST-002");

        userRepository.saveAndFlush(user);

        UserEntity otherUser = new UserEntity("Anna", "Test");
        otherUser.addCard("TEST-003");

        userRepository.saveAndFlush(otherUser);

        Page<CardEntity> result = cardRepository.findAll(
                CardSpecification.hasFirstName("Max")
                        .and(CardSpecification.hasSurname("Test")),
                PageRequest.of(0, 1, Sort.by("id")));

        assertEquals(2L, result.getTotalElements());
        assertEquals(2, result.getTotalPages());
        assertEquals(1, result.getContent().size());
        assertEquals("Max",
                result.getContent().get(0).getUser().getFirstName());
    }

    @Test
    void shouldDeactivateAndActivateCard() {
        UserEntity user = new UserEntity("Max", "Test");
        CardEntity card = user.addCard("TEST-001");

        userRepository.saveAndFlush(user);

        assertEquals(1,
                cardRepository.updateActiveStatus(card.getId(), false));

        entityManager.clear();

        CardEntity deactivated = cardRepository.findById(card.getId())
                .orElseThrow();

        assertFalse(deactivated.isActive());

        assertEquals(1,
                cardRepository.updateActiveStatus(card.getId(), true));

        entityManager.clear();

        CardEntity activated = cardRepository.findById(card.getId())
                .orElseThrow();

        assertTrue(activated.isActive());
    }

    @Test
    void shouldDeleteCardsWhenUserIsDeleted() {
        UserEntity user = new UserEntity("Max", "Test");
        user.addCard("TEST-001");
        user.addCard("TEST-002");

        userRepository.saveAndFlush(user);

        Long userId = user.getId();

        assertEquals(2L, cardRepository.countByUserId(userId));

        entityManager.clear();

        userRepository.deleteById(userId);
        userRepository.flush();

        entityManager.clear();

        assertFalse(userRepository.existsById(userId));
        assertEquals(0L, cardRepository.countByUserId(userId));
    }
}
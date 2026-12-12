package com.innowise.academy.userdao.service.impl;


import com.innowise.academy.userdao.exception.ResourceNotFoundException;
import com.innowise.academy.userdao.model.entity.CardEntity;
import com.innowise.academy.userdao.model.entity.UserEntity;
import com.innowise.academy.userdao.repository.CardRepository;
import com.innowise.academy.userdao.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CardServiceImplTest {
    @Mock
    private CardRepository cardRepository;
    @Mock
    private UserRepository userRepository;
    @Mock
    private UserEntity user;
    @Mock
    private CardEntity card;
    @InjectMocks
    private CardServiceImpl cardService;
    @Test
    void shouldCreateCardWhenUserHasFourCards(){
        when(userRepository.findLockedById(1L)).thenReturn(Optional.of(user));
        when(user.getId()).thenReturn(1L);
        when(cardRepository.countByUserId(1L)).thenReturn(4L);
        when(user.addCard("Test-01")).thenReturn(card);
        when(cardRepository.save(card)).thenReturn(card);
        CardEntity result = cardService.createCard(1L, "Test-01");
        assertSame(card, result);
        verify(cardRepository).save(card);

    }

    @Test
    void shouldRejectCardCreationWhenUserHasFiveCards(){
        when(userRepository.findLockedById(1L)).thenReturn(Optional.of(user));
        when(user.getId()).thenReturn(1L);
        when(cardRepository.countByUserId(1L)).thenReturn(5L);
        assertThrows(IllegalStateException.class, ()->cardService.createCard(1L, "Test-02"));
        verify(cardRepository,never()).save(any(CardEntity.class));
    }
    @Test
    void shouldRejectCardCreationWhenUserDoesNotExist(){
        when(userRepository.findLockedById(1L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class,() -> cardService.createCard(1L, "Test-03"));
        verify(cardRepository, never()).save(any(CardEntity.class));
    }
}

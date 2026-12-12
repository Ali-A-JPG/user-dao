package com.innowise.academy.userdao.service;

import com.innowise.academy.userdao.model.entity.CardEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface CardService {
    CardEntity createCard(Long userId, String cardNumber);
    Page<CardEntity> getAllCards(String firstName, String surname, Pageable pageable);
    CardEntity getCardById(Long id);
    List<CardEntity> getCardsByUserId(Long userId);
    CardEntity updateCard (Long id, String cardNumber);
    void updateActiveStatus (Long id, boolean active);

}

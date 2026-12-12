package com.innowise.academy.userdao.service.impl;

import com.innowise.academy.userdao.exception.ResourceNotFoundException;
import com.innowise.academy.userdao.model.entity.CardEntity;
import com.innowise.academy.userdao.model.entity.UserEntity;
import com.innowise.academy.userdao.repository.CardRepository;
import com.innowise.academy.userdao.repository.UserRepository;
import com.innowise.academy.userdao.repository.specification.CardSpecification;
import com.innowise.academy.userdao.service.CardService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CardServiceImpl implements CardService {
    private static final int MAX_CARDS = 5;

    private final CardRepository cardRepository;
    private final UserRepository userRepository;

    public CardServiceImpl(CardRepository cardRepository, UserRepository userRepository) {
        this.cardRepository = cardRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public CardEntity createCard( Long userId, String cardNumber){
        UserEntity user = userRepository.findLockedById(userId).orElseThrow(()-> new ResourceNotFoundException("User not found with id: " + userId) );
        if ( cardRepository.countByUserId(user.getId()) >= MAX_CARDS){
            throw new IllegalStateException("Card number is too large");
        }
        CardEntity card = user.addCard(cardNumber);
        return cardRepository.save(card);
    }

    @Override
    public Page<CardEntity> getAllCards(String firstName, String surname, Pageable pageable) {
        Specification <CardEntity> specification = CardSpecification.hasFirstName(firstName).and(CardSpecification.hasSurname(surname));
    return cardRepository.findAll(specification, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public CardEntity getCardById(Long id){
        return cardRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Card not found with id: " + id));

    }

    @Override
    @Transactional(readOnly = true)
    public List<CardEntity> getCardsByUserId(Long userId){
        if(!userRepository.existsById(userId)){
            throw new ResourceNotFoundException("User not found with id: " + userId);
        }
        return cardRepository.findAllByUserId(userId);
    }

    @Override
    @Transactional
    public CardEntity updateCard(Long id, String cardNumber){
        CardEntity card = getCardById(id);
        card.setCardNumber(cardNumber);
        return card;
    }

    @Override
    @Transactional
    public void updateActiveStatus(Long id, boolean active){
        int affectedRows = cardRepository.updateActiveStatus(id, active);
        if (affectedRows == 0){
            throw new ResourceNotFoundException("Card not found with id: " + id);
        }
    }
}

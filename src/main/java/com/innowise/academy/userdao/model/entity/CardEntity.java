package com.innowise.academy.userdao.model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cards")
public class CardEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne( fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Column(name = "card_number", nullable = false, unique = true, length = 19)
    private String cardNumber;
    @Column(nullable = false)
    private boolean active = true;

    protected CardEntity() {

    }

    public CardEntity(UserEntity user, String cardNumber) {
        this.user = user;
        this.cardNumber = cardNumber;
    }


    public Long getId() {
        return id;
    }
    public UserEntity getUser() {
        return user;
    }
    public String getCardNumber() {
        return cardNumber;
    }
    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    public boolean isActive() {
        return active;
    }
    public void setActive(boolean active) {
        this.active = active;
    }

}

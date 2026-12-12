package com.innowise.academy.userdao.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="users")
public class UserEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;
    @Column(nullable = false, length = 100)
    private String surname;
    @Column(nullable = false)
    private boolean active =true;

    @OneToMany(
            mappedBy = "user",
            cascade ={
                    CascadeType.PERSIST,
                    CascadeType.MERGE,
                    CascadeType.REMOVE
            }
    )
   private List<CardEntity> cards = new ArrayList<>();

    protected UserEntity() {
    }

    public UserEntity( String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
    }
    public Long getId() {
        return id;
    }
    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getSurname() {
        return surname;
    }
    public void setSurname(String surname) {
        this.surname = surname;
    }
    public boolean isActive() {
        return active;
    }
    public void setActive(boolean active) {
        this.active = active;
    }

    public List<CardEntity> getCards() {
        return List.copyOf(cards);
    }

    public CardEntity addCard(String cardNumber) {
        CardEntity card = new CardEntity(this, cardNumber);
        cards.add(card);
        return card;
    }

}

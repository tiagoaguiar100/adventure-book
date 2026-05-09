package com.exercise.adventurebook.model.entity;

import com.exercise.adventurebook.model.enums.ConsequenceType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int health = 10;
    private Long bookId;
    private Long sectionId;

    public Player(String name, int health, Long bookId, Long sectionId) {
        this.name = name;
        this.health = health;
        this.bookId = bookId;
        this.sectionId = sectionId;
    }

    public Player() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public Long getSectionId() {
        return sectionId;
    }

    public void setSectionId(Long sectionId) {
        this.sectionId = sectionId;
    }

    public void affectHealth(int amount, ConsequenceType type) {
        switch (type) {
            case LOSE_HEALTH -> {
                if (this.health - amount < 0) {
                    throw new IllegalStateException("You lost all of your health!");
                }
                this.health -= amount;
            }
            case GAIN_HEALTH -> this.health += amount;
        };
    }
}

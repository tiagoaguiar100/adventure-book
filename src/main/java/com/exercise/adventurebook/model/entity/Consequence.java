package com.exercise.adventurebook.model.entity;

import com.exercise.adventurebook.model.enums.ConsequenceType;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class Consequence {

    @Id
    @GeneratedValue
    private Long id;

    @Enumerated(EnumType.STRING)
    private ConsequenceType type;
    @Column(name = "consequence_value")
    private String value;
    private String text;

    @OneToOne
    @JoinColumn(name = "option_id")
    @JsonBackReference
    private Option option;

    public Consequence(ConsequenceType type, String value, String text) {
        this.type = type;
        this.value = value;
        this.text = text;
    }

    public Consequence() {

    }

    public ConsequenceType getType() {
        return type;
    }

    public void setType(ConsequenceType type) {
        this.type = type;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Option getOption() {
        return option;
    }

    public void setOption(Option option) {
        this.option = option;
    }
}
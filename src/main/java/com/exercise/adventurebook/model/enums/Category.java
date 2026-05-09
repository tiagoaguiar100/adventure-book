package com.exercise.adventurebook.model.enums;

public enum Category {
    FICTION("FICTION"),
    SCIENCE("SCIENCE"),
    HORROR("HORROR"),
    ADVENTURE("ADVENTURE");

    private final String label;

    Category(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
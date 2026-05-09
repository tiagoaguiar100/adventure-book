package com.exercise.adventurebook.model.enums;

public enum ConsequenceType {
    LOSE_HEALTH("LOSE_HEALTH"),
    GAIN_HEALTH("GAIN_HEALTH");

    private final String label;

    ConsequenceType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
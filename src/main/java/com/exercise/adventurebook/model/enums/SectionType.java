package com.exercise.adventurebook.model.enums;

public enum SectionType {
    BEGIN("BEGIN"),
    NODE("NODE"),
    END("END");

    private final String label;

    SectionType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
package com.exercise.adventurebook.model.dto;

public record OptionDTO(
        String description,
        int gotoId,
        ConsequenceDTO consequence
) {}

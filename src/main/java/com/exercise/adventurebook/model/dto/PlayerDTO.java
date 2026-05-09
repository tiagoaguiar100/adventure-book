package com.exercise.adventurebook.model.dto;

public record PlayerDTO(
     String name,
     int health,
     Long bookId,
     Long sectionId
) {}

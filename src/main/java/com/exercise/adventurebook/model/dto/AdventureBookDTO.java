package com.exercise.adventurebook.model.dto;

import java.util.List;

public record AdventureBookDTO(
        String title,
        String author,
        String difficulty,
        String category,
        List<SectionDTO> sections
) {}
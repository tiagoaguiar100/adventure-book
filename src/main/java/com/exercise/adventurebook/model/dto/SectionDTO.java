package com.exercise.adventurebook.model.dto;

import com.exercise.adventurebook.model.enums.SectionType;

import java.util.List;

public record SectionDTO (
        int id,
        String text,
        String type,
        List<OptionDTO> options
) {}

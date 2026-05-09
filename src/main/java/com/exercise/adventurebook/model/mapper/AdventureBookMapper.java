package com.exercise.adventurebook.model.mapper;

import com.exercise.adventurebook.model.dto.AdventureBookDTO;
import com.exercise.adventurebook.model.dto.ConsequenceDTO;
import com.exercise.adventurebook.model.dto.OptionDTO;
import com.exercise.adventurebook.model.dto.SectionDTO;
import com.exercise.adventurebook.model.entity.AdventureBook;
import com.exercise.adventurebook.model.entity.Consequence;
import com.exercise.adventurebook.model.entity.Option;
import com.exercise.adventurebook.model.entity.Section;
import com.exercise.adventurebook.model.enums.Category;
import com.exercise.adventurebook.model.enums.ConsequenceType;
import com.exercise.adventurebook.model.enums.Difficulty;
import com.exercise.adventurebook.model.enums.SectionType;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class AdventureBookMapper {
    public static List<AdventureBookDTO> convertAdventureBookListToDto(List<AdventureBook> adventureBooks) {
        return adventureBooks.stream().map(adventureBook -> convertToDto(adventureBook)).toList();
    }

    public static AdventureBookDTO convertToDto(AdventureBook adventureBook) {
        return new AdventureBookDTO(
                adventureBook.getTitle(),
                adventureBook.getAuthor(),
                adventureBook.getDifficulty() != null ? adventureBook.getDifficulty().getLabel() : null,
                adventureBook.getCategory() != null ? adventureBook.getCategory().getLabel() : null,
                adventureBook.getSections().stream().map(section -> convertToDto(section)).toList()
        );
    }

    public static SectionDTO convertToDto(Section section) {
        return new SectionDTO(
                section.getId(),
                section.getText(),
                section.getType() != null ? section.getType().getLabel() : null,
                section.getOptions().stream().map(option -> convertToDto(option)).toList()
        );
    }

    public static List<OptionDTO> convertOptionsListToDto(List<Option> options) {
        return options.stream().map(option -> convertToDto(option)).toList();
    }

    public static OptionDTO convertToDto(Option option) {
        return new OptionDTO(
                option.getDescription(),
                option.getGotoId(),
                option.getConsequence() != null ? convertToDto(option.getConsequence()) : null
        );
    }

    public static ConsequenceDTO convertToDto(Consequence consequence) {
        return new ConsequenceDTO(
                consequence.getType() != null ? consequence.getType().getLabel() : null,
                consequence.getValue(),
                consequence.getText()
        );
    }

    public static AdventureBook convertFromDto(AdventureBookDTO dto) {
        List<Section> sections = dto.sections().stream()
                .map(AdventureBookMapper::toSectionEntity)
                .toList();

        AdventureBook book = new AdventureBook(
                dto.title(),
                dto.author(),
                Difficulty.valueOf(dto.difficulty()),
                dto.category() != null ? Category.valueOf(dto.category()) : null,
                sections
        );

        sections.forEach(s -> s.setAdventureBook(book));

        return book;
    }

    private static Section toSectionEntity(SectionDTO dto) {
        List<Option> options = Optional.ofNullable(dto.options())
                .orElse(Collections.emptyList())
                .stream()
                .map(AdventureBookMapper::toOptionEntity)
                .toList();

        Section section = new Section(
                dto.id(),
                dto.text(),
                SectionType.valueOf(dto.type()),
                options
        );

        options.forEach(o -> o.setSection(section));
        return section;
    }

    private static Option toOptionEntity(OptionDTO dto) {
        Consequence consequence = Optional.ofNullable(dto.consequence())
                .map(c -> new Consequence(ConsequenceType.valueOf(c.type()), c.value(), c.text()))
                .orElse(null);

        Option option = new Option(dto.description(), dto.gotoId(), consequence);

        if (consequence != null) {
            consequence.setOption(option);
        }
        return option;
    }
}

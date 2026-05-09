package com.exercise.adventurebook.repository;

import com.exercise.adventurebook.model.entity.Section;
import com.exercise.adventurebook.model.enums.SectionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface SectionRepository extends JpaRepository<Section, Long>, JpaSpecificationExecutor<Section> {

    Optional<Section> findByAdventureBook_IdAndType(Long bookId, SectionType type);

    Optional<Section> findByAdventureBook_IdAndId(Long bookId, Long id);
}

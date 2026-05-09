package com.exercise.adventurebook.repository;

import com.exercise.adventurebook.model.entity.Option;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface OptionRepository extends JpaRepository<Option, Long>, JpaSpecificationExecutor<Option> {

    Optional<Option> findBySection_IdAndGotoId(Long sectionId, Long goToId);

    Optional<Option> findBySection_SectionIdAndGotoId(Long sectionId, Long goToId);

}

package com.exercise.adventurebook.repository;

import com.exercise.adventurebook.model.entity.AdventureBook;
import com.exercise.adventurebook.model.entity.Section;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface AdventureBookRepository extends JpaRepository<AdventureBook, Long>, JpaSpecificationExecutor<AdventureBook> {

    Optional<AdventureBook> findByTitleAndAuthor(String title, String author);
}

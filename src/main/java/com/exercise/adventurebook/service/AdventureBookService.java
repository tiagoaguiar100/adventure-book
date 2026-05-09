package com.exercise.adventurebook.service;

import com.exercise.adventurebook.model.dto.AdventureBookDTO;
import com.exercise.adventurebook.model.entity.AdventureBook;
import com.exercise.adventurebook.model.enums.Category;
import com.exercise.adventurebook.model.enums.Difficulty;
import com.exercise.adventurebook.model.mapper.AdventureBookMapper;
import com.exercise.adventurebook.repository.AdventureBookRepository;
import jakarta.persistence.criteria.Predicate;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class AdventureBookService {

    private final AdventureBookRepository repository;

    public AdventureBookService(AdventureBookRepository repository) {
        this.repository = repository;
    }

    public List<AdventureBook> getAllAdventureBooks() {
        return repository.findAll();
    }

    public Optional<AdventureBook> getAdventureBookById(int id) {
        return repository.findById(Long.valueOf(id));
    }

    public List<AdventureBook> findAdventureBooks(String title,
                                            String author,
                                            Category category,
                                            Difficulty difficulty) {
        return repository.findAll((root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (title != null) {
                predicates.add(cb.like(
                        cb.lower(root.get("title")),
                        "%" + title.toLowerCase() + "%"
                ));
            }

            if (author != null) {
                predicates.add(cb.like(
                        cb.lower(root.get("author")),
                        "%" + author.toLowerCase() + "%"
                ));
            }

            if (category != null) {
                predicates.add(cb.equal(root.get("category"), category));
            }

            if (difficulty != null) {
                predicates.add(cb.equal(root.get("difficulty"), difficulty));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        });
    }

    public Optional<AdventureBook> updateCategory(int id, Category category) {
        Optional<AdventureBook> book = repository.findById(Long.valueOf(id));
        if(book.isPresent()) {
            AdventureBook adventureBook = book.get();

            adventureBook.setCategory(category);
            repository.save(adventureBook);
        }
        return book;
    }

    public void createAdventureBook(AdventureBookDTO adventureBookDTO) {
        Optional<AdventureBook> book = repository.findByTitleAndAuthor(adventureBookDTO.title(), adventureBookDTO.author());
        if(book.isEmpty()) {
            AdventureBook adventureBook = AdventureBookMapper.convertFromDto(adventureBookDTO);
            repository.save(adventureBook);
        }
    }
}

package com.exercise.adventurebook.model.entity;

import com.exercise.adventurebook.model.enums.SectionType;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Section {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sectionId;

    private int id;
    private String text;
    @Enumerated(EnumType.STRING)
    private SectionType type;

    @OneToMany(mappedBy = "section", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Option> options;

    @ManyToOne
    @JoinColumn(name = "adventurebook_id")
    @JsonBackReference
    private AdventureBook adventureBook;

    public Section(int id, String text, SectionType type, List<Option> options) {
        this.id = id;
        this.text = text;
        this.type = type;
        this.options = options;
    }

    public Section() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public SectionType getType() {
        return type;
    }

    public void setType(SectionType type) {
        this.type = type;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public List<Option> getOptions() {
        return options;
    }

    public void setOptions(List<Option> options) {
        this.options = options;
    }

    public AdventureBook getAdventureBook() {
        return adventureBook;
    }

    public void setAdventureBook(AdventureBook adventureBook) {
        this.adventureBook = adventureBook;
    }

    public Long getSectionId() {
        return sectionId;
    }
}

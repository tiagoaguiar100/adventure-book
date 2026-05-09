package com.exercise.adventurebook.model.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
public class Option {
    @Id
    @GeneratedValue
    private Long id;
    private String description;
    private int gotoId;

    @OneToOne(mappedBy = "option", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private Consequence consequence;

    @ManyToOne
    @JoinColumn(name = "section_id")
    @JsonBackReference
    private Section section;

    public Option(String description,  int gotoId, Consequence consequence) {
        this.description = description;
        this.gotoId = gotoId;
        this.consequence = consequence;
    }

    public Option() {
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getGotoId() {
        return gotoId;
    }

    public void setGotoId(int gotoId) {
        this.gotoId = gotoId;
    }

    public Consequence getConsequence() {
        return consequence;
    }

    public void setConsequence(Consequence consequence) {
        this.consequence = consequence;
    }

    public Section getSection() {
        return section;
    }

    public void setSection(Section section) {
        this.section = section;
    }
}

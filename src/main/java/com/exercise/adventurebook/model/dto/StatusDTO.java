package com.exercise.adventurebook.model.dto;

import com.exercise.adventurebook.model.entity.Player;

import java.util.List;

public class StatusDTO {

    Player player;
    String sectionText;
    String previousOptionText;
    List<OptionDTO> options;

    public StatusDTO(Player player, String sectionText, List<OptionDTO> options) {
        this.player = player;
        this.sectionText = sectionText;
        this.options = options;
    }

    public StatusDTO(Player player, String sectionText, String previousOptionText, List<OptionDTO> options) {
        this.player = player;
        this.sectionText = sectionText;
        this.previousOptionText = previousOptionText;
        this.options = options;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public String getSectionText() {
        return sectionText;
    }

    public void setSectionText(String sectionText) {
        this.sectionText = sectionText;
    }

    public String getPreviousOptionText() {
        return previousOptionText;
    }

    public void setPreviousOptionText(String previousOptionText) {
        this.previousOptionText = previousOptionText;
    }

    public List<OptionDTO> getOptions() {
        return options;
    }

    public void setOptions(List<OptionDTO> options) {
        this.options = options;
    }
}

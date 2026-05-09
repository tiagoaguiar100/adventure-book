package com.exercise.adventurebook.service;

import com.exercise.adventurebook.model.dto.StatusDTO;
import com.exercise.adventurebook.model.entity.*;
import com.exercise.adventurebook.model.enums.SectionType;
import com.exercise.adventurebook.model.mapper.AdventureBookMapper;
import com.exercise.adventurebook.repository.OptionRepository;
import com.exercise.adventurebook.repository.PlayerRepository;
import com.exercise.adventurebook.repository.SectionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GameService {

    private final SectionRepository sectionRepository;
    private final PlayerRepository playerRepository;
    private final OptionRepository optionRepository;

    public Player currentPlayer;

    public GameService(SectionRepository sectionRepository,
                       PlayerRepository playerRepository,
                       OptionRepository optionRepository) {
        this.sectionRepository = sectionRepository;
        this.playerRepository = playerRepository;
        this.optionRepository = optionRepository;
    }

    public StatusDTO readById(Long bookId) {
        if(currentPlayer == null) {
            // return "No current player found, please register one first";
            //FIXME error message when there is no current player
            return null;
        }

        Optional<Section> section = sectionRepository.findByAdventureBook_IdAndType(Long.valueOf(bookId), SectionType.BEGIN);
        if(section.isPresent()) {
            Section s = section.get();
            currentPlayer.setBookId(bookId);
            currentPlayer.setSectionId(Long.valueOf(s.getSectionId()));

            return new StatusDTO(
                    currentPlayer,
                    s.getText(),
                    AdventureBookMapper.convertOptionsListToDto(s.getOptions())
            );
        } else {
            return null;
        }
    }

    public StatusDTO jumpToSection(Long id) {
        if(currentPlayer == null) {
            // return "No current player found, please register one first";
            //FIXME error message when there is no current player
            return null;
        }

        //FIXME Validation to check if id is valid within its options/book

        Optional<Section> section = sectionRepository.findByAdventureBook_IdAndId(currentPlayer.getBookId(), id);
        if(section.isPresent()) {
            Section s = section.get();
            Optional<Option> previousOption = optionRepository.findBySection_SectionIdAndGotoId(currentPlayer.getSectionId(), Long.valueOf(s.getId()));

            currentPlayer.setSectionId(Long.valueOf(s.getSectionId()));

            String previousOptionText = null;
            if(previousOption.isPresent()) {
                previousOptionText = previousOption.get().getDescription();
                Consequence consequence = previousOption.get().getConsequence();
                if(consequence != null) {
                    try {
                        currentPlayer.affectHealth(Integer.valueOf(consequence.getValue()), consequence.getType());
                    } catch (IllegalStateException e) {
                        //FIXME error message when there is no more health
                       return null;
                    }
                }
            }

            return new StatusDTO(
                    currentPlayer,
                    s.getText(),
                    previousOptionText,
                    AdventureBookMapper.convertOptionsListToDto(s.getOptions())
            );
        } else {
            return null;
        }
    }

    public Player register(String name) {
        if(currentPlayer != null) {
            if(currentPlayer.getName().equals(name)) {
              return currentPlayer;
            }
            playerRepository.save(currentPlayer);
            currentPlayer = null;
        }

        Player player = new Player();
        player.setName(name);
        playerRepository.save(player);
        currentPlayer = player;

        return player;
    }

    public List<Player> getPlayers() {
       return playerRepository.findAll();
    }
}

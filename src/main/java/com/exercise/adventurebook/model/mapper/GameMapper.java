package com.exercise.adventurebook.model.mapper;

import com.exercise.adventurebook.model.dto.PlayerDTO;
import com.exercise.adventurebook.model.entity.Player;

import java.util.List;

public class GameMapper {
    public static List<PlayerDTO> convertPlayerListToDto(List<Player> players) {
        return players.stream().map(player -> convertToDto(player)).toList();
    }

    public static PlayerDTO convertToDto(Player player) {
        return new PlayerDTO(
                player.getName(),
                player.getHealth(),
                player.getBookId(),
                player.getSectionId()
        );
    }
}

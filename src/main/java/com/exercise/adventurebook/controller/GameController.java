package com.exercise.adventurebook.controller;

import com.exercise.adventurebook.model.dto.PlayerDTO;
import com.exercise.adventurebook.model.dto.PlayerRequest;
import com.exercise.adventurebook.model.dto.StatusDTO;
import com.exercise.adventurebook.model.entity.Player;
import com.exercise.adventurebook.model.mapper.GameMapper;
import com.exercise.adventurebook.service.GameService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/game")
public class GameController {

    private final GameService service;

    public GameController(GameService service) {
        this.service = service;
    }

    @Operation(summary = "Choose the book to read")
    @GetMapping("/read/{bookId}")
    public StatusDTO readById(@PathVariable Long bookId) {
        return service.readById(bookId);
    }

    @Operation(summary = "Jump to next section")
    @GetMapping("/jump/{sectionId}")
    public StatusDTO jumpToSection(@PathVariable Long sectionId) {
        return service.jumpToSection(Long.valueOf(sectionId));
    }

    @Operation(summary = "Register new player")
    @PostMapping("/register")
    public PlayerDTO registerPlayer(@RequestBody PlayerRequest playerDTO) {
        return GameMapper.convertToDto(service.register(playerDTO.name()));
    }

    @Operation(summary = "List all players")
    @GetMapping("/players")
    public List<PlayerDTO> getAllPlayers() {
        return GameMapper.convertPlayerListToDto(service.getPlayers());
    }
}

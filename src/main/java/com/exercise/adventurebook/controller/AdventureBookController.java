package com.exercise.adventurebook.controller;

import com.exercise.adventurebook.model.dto.AdventureBookDTO;
import com.exercise.adventurebook.model.entity.AdventureBook;
import com.exercise.adventurebook.model.enums.Category;
import com.exercise.adventurebook.model.enums.Difficulty;
import com.exercise.adventurebook.model.mapper.AdventureBookMapper;
import com.exercise.adventurebook.service.AdventureBookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/adventure-book")
@Validated
public class AdventureBookController {

    private final AdventureBookService service;

    public AdventureBookController(AdventureBookService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all adventure books")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Found all adventure books",
                    content = @Content(array = @ArraySchema(
                            schema = @Schema(implementation = AdventureBookDTO.class)))),
    })
    public List<AdventureBookDTO> getAllAdventureBooks() {
        return AdventureBookMapper.convertAdventureBookListToDto(service.getAllAdventureBooks());
    }

    @Operation(summary = "Get an adventure book by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Found the adventure book",
                    content = { @Content(mediaType = "application/json",
                            schema = @Schema(implementation = AdventureBookDTO.class)) }),
            @ApiResponse(responseCode = "400", description = "Invalid ID",
                    content = @Content),
            @ApiResponse(responseCode = "404", description = "Adventure book not found",
                    content = @Content)
    })
    @GetMapping("/{id}")
    public ResponseEntity<AdventureBookDTO> getAdventureBookById(@Min(1) @PathVariable int id) {
        return service.getAdventureBookById(id)
                .map(book -> AdventureBookMapper.convertToDto(book))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Search for adventure books with params")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Found the adventure book",
                    content = @Content(array = @ArraySchema(
                            schema = @Schema(implementation = AdventureBookDTO.class)))),
            @ApiResponse(responseCode = "404", description = "Adventure book not found",
                    content = @Content)
    })
    @GetMapping("/search")
    public ResponseEntity<List<AdventureBookDTO>> searchByAttribute(@RequestParam(required = false) String title,
                                                 @RequestParam(required = false) String author,
                                                 @RequestParam(required = false) Category category,
                                                 @RequestParam(required = false) Difficulty difficulty) {
        List<AdventureBook> adventureBooks = service.findAdventureBooks(title, author, category, difficulty);
        if(adventureBooks.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(AdventureBookMapper.convertAdventureBookListToDto(adventureBooks));
        }
    }

    @Operation(summary = "Add category to an adventure book by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "The updated adventure book",
                    content = { @Content(mediaType = "application/json",
                            schema = @Schema(implementation = AdventureBookDTO.class)) }),
            @ApiResponse(responseCode = "400", description = "Invalid ID",
                    content = @Content),
            @ApiResponse(responseCode = "404", description = "Adventure book not found",
                    content = @Content)
    })
    @PatchMapping("/{id}/category")
    public ResponseEntity<AdventureBookDTO> addCategory(@Min(1) @PathVariable int id,
            @RequestParam Category category) {
        return service.updateCategory(id, category)
                .map(book -> AdventureBookMapper.convertToDto(book))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Remove category to an adventure book by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "The updated adventure book",
                    content = { @Content(mediaType = "application/json",
                            schema = @Schema(implementation = AdventureBookDTO.class)) }),
            @ApiResponse(responseCode = "400", description = "Invalid ID",
                    content = @Content),
            @ApiResponse(responseCode = "404", description = "Adventure book not found",
                    content = @Content)
    })
    @DeleteMapping("/{id}/category")
    public ResponseEntity<AdventureBookDTO> deleteCategory(@Min(1) @PathVariable int id) {
        return service.updateCategory(id, null)
                .map(book -> AdventureBookMapper.convertToDto(book))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Add new book to database")
    @PostMapping
    public ResponseEntity createAdventureBook(@RequestBody AdventureBookDTO adventureBook) {
        service.createAdventureBook(adventureBook);
        return ResponseEntity.ok().build();
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String,String>> handleInternalValidation(ConstraintViolationException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of(
                        "error", "Validation Failed",
                        "message", e.getMessage()
                ));
    }
}

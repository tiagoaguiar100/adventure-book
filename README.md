# Getting Started

### How to build and run
* mvn clean install
* mvn spring-boot:run

After successfully running swagger is available at http://localhost:8080/docs

## How to play

1. Register a player through the endpoint http://localhost:8080/api/game/register
2. Choose the book you want to read on http://localhost:8080/api/game/read
3. Jump to the sections following the information retrieved (Status) http://localhost:8080/api/game/jump

## Project

The example books are written on the DB in-memory (H2), as soon as the server starts (DataInitializer class).

In this project exists two controllers:
* AdventureBookController manages adventure books 
* GameControler responsible for playing the book

### AdventureBookController
Responsible to complete objectives 1, 2 and 6, basically having crud operations on books

### GameController
Responsible to achive objectives 3, 4 and 5:

* handles the logic of start reading a book 
* handles the logic of jumping through sections to pursue the end game
* having an entity for Player in order to register and save its process 
 
## Future improvements
* Use lombock
* Use mapstruct
* Improve validation on endpoints jump to detect invalid jumps
* Improve the end game, in case of loosing or winning
* Adding validation on DataInitializer and on create book endpoint to check for invalid books
* Unit tests

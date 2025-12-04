package com.example.controller;

import com.example.model.Game;
import com.example.service.GameService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/games")
public class GameController {

    private final GameService service;

    public GameController(GameService service) {
        this.service = service;
    }

    @GetMapping
    public List<Game> getAll() {
        return service.findAll();
    }

    // Now expects service.getById(...) to return Game or null (not Optional)
    @GetMapping("/{id}")
    public ResponseEntity<Game> getById(@PathVariable String id) {
        Game game = service.getById(id);
        return (game != null) ? ResponseEntity.ok(game) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Game> create(@Validated @RequestBody Game game) {
        Game created = service.create(game);
        return ResponseEntity.created(URI.create("/api/games/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Game> update(@PathVariable String id, @Validated @RequestBody Game payload) {
        Game existing = service.getById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        existing.setTitle(payload.getTitle());
        existing.setGenre(payload.getGenre());
        existing.setPrice(payload.getPrice());
        Game updated = service.update(existing);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        Game existing = service.getById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

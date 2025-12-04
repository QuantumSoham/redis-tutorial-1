package com.example.service;

import com.example.model.Game;
import com.example.repository.GameRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GameService {
    private final GameRepository repo;

    public GameService(GameRepository repo) {
        this.repo = repo;
    }

    public List<Game> findAll() {
        return repo.findAll();
    }

    // Return the entity (or null) so caching works cleanly
    @Cacheable(value = "games", key = "#id")
    public Game getById(String id) {
        return repo.findById(id).orElse(null);
    }

    @CachePut(value = "games", key = "#result.id")
    public Game create(Game game) {
        return repo.save(game);
    }

    @CachePut(value = "games", key = "#game.id")
    public Game update(Game game) {
        return repo.save(game);
    }

    @CacheEvict(value = "games", key = "#id")
    public void delete(String id) {
        repo.deleteById(id);  
    }
}


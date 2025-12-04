package com.example.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.model.Game;

@Repository
public interface GameRepository extends MongoRepository<Game,String>
{

}

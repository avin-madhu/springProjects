package com.techDuoBackend.TechDuoBackend.Repositories;

import com.techDuoBackend.TechDuoBackend.Entites.Game;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GameRepo extends MongoRepository<Game,String> {
}

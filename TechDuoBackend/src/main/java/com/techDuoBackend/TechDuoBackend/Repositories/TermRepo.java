package com.techDuoBackend.TechDuoBackend.Repositories;

import com.techDuoBackend.TechDuoBackend.Entites.Term;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TermRepo extends MongoRepository<Term, String> {
}

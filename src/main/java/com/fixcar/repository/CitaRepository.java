package com.fixcar.repository;

import com.fixcar.model.Cita;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CitaRepository extends MongoRepository<Cita, String> {
}

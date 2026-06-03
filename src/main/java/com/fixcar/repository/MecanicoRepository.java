package com.fixcar.repository;

import com.fixcar.model.Mecanico;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MecanicoRepository extends MongoRepository<Mecanico, String> {
}

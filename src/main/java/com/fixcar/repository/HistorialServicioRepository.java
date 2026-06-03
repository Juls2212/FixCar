package com.fixcar.repository;

import com.fixcar.model.HistorialServicio;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface HistorialServicioRepository extends MongoRepository<HistorialServicio, String> {
}

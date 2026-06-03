package com.fixcar.repository;

import com.fixcar.model.EstadoServicio;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EstadoServicioRepository extends MongoRepository<EstadoServicio, String> {
}

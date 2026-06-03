package com.fixcar.service;

import com.fixcar.dto.CitaRequest;
import com.fixcar.dto.CitaResponse;

import java.util.List;

public interface CitaService {

    CitaResponse crearCita(CitaRequest request);

    List<CitaResponse> listarCitas();

    CitaResponse consultarCita(String id);

    CitaResponse actualizarCita(String id, CitaRequest request);

    void eliminarCita(String id);
}

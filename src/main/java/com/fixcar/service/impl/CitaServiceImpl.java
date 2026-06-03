package com.fixcar.service.impl;

import com.fixcar.dto.CitaRequest;
import com.fixcar.dto.CitaResponse;
import com.fixcar.model.Cita;
import com.fixcar.repository.CitaRepository;
import com.fixcar.service.CitaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CitaServiceImpl implements CitaService {

    private final CitaRepository citaRepository;

    public CitaServiceImpl(CitaRepository citaRepository) {
        this.citaRepository = citaRepository;
    }

    @Override
    public CitaResponse crearCita(CitaRequest request) {
        Cita cita = new Cita();
        cita.setFecha(request.getFecha());
        cita.setHora(request.getHora());
        cita.setDescripcion(request.getDescripcion());
        cita.setEstado(request.getEstado());
        cita.setIdUsuario(request.getIdUsuario());
        cita.setIdVehiculo(request.getIdVehiculo());

        Cita citaGuardada = citaRepository.save(cita);
        return mapToResponse(citaGuardada);
    }

    @Override
    public List<CitaResponse> listarCitas() {
        return citaRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CitaResponse consultarCita(String id) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada con id: " + id));

        return mapToResponse(cita);
    }

    @Override
    public CitaResponse actualizarCita(String id, CitaRequest request) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada con id: " + id));

        cita.setFecha(request.getFecha());
        cita.setHora(request.getHora());
        cita.setDescripcion(request.getDescripcion());
        cita.setEstado(request.getEstado());
        cita.setIdUsuario(request.getIdUsuario());
        cita.setIdVehiculo(request.getIdVehiculo());

        Cita citaActualizada = citaRepository.save(cita);
        return mapToResponse(citaActualizada);
    }

    @Override
    public void eliminarCita(String id) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada con id: " + id));

        citaRepository.delete(cita);
    }

    private CitaResponse mapToResponse(Cita cita) {
        return new CitaResponse(
                cita.getId(),
                cita.getFecha(),
                cita.getHora(),
                cita.getDescripcion(),
                cita.getEstado(),
                cita.getIdUsuario(),
                cita.getIdVehiculo()
        );
    }
}

package com.fixcar.service.impl;

import com.fixcar.dto.EstadoServicioRequest;
import com.fixcar.dto.EstadoServicioResponse;
import com.fixcar.model.EstadoServicio;
import com.fixcar.repository.EstadoServicioRepository;
import com.fixcar.service.EstadoServicioService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EstadoServicioServiceImpl implements EstadoServicioService {

    private final EstadoServicioRepository estadoServicioRepository;

    public EstadoServicioServiceImpl(EstadoServicioRepository estadoServicioRepository) {
        this.estadoServicioRepository = estadoServicioRepository;
    }

    @Override
    public EstadoServicioResponse crearEstadoServicio(EstadoServicioRequest request) {
        EstadoServicio estadoServicio = new EstadoServicio();
        estadoServicio.setIdCita(request.getIdCita());
        estadoServicio.setIdVehiculo(request.getIdVehiculo());
        estadoServicio.setEstado(request.getEstado());
        estadoServicio.setDescripcion(request.getDescripcion());
        estadoServicio.setFechaActualizacion(request.getFechaActualizacion());

        EstadoServicio estadoServicioGuardado = estadoServicioRepository.save(estadoServicio);
        return mapToResponse(estadoServicioGuardado);
    }

    @Override
    public List<EstadoServicioResponse> listarEstadosServicio() {
        return estadoServicioRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public EstadoServicioResponse consultarEstadoServicio(String id) {
        EstadoServicio estadoServicio = estadoServicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estado de servicio no encontrado con id: " + id));

        return mapToResponse(estadoServicio);
    }

    @Override
    public EstadoServicioResponse actualizarEstadoServicio(String id, EstadoServicioRequest request) {
        EstadoServicio estadoServicio = estadoServicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estado de servicio no encontrado con id: " + id));

        estadoServicio.setIdCita(request.getIdCita());
        estadoServicio.setIdVehiculo(request.getIdVehiculo());
        estadoServicio.setEstado(request.getEstado());
        estadoServicio.setDescripcion(request.getDescripcion());
        estadoServicio.setFechaActualizacion(request.getFechaActualizacion());

        EstadoServicio estadoServicioActualizado = estadoServicioRepository.save(estadoServicio);
        return mapToResponse(estadoServicioActualizado);
    }

    @Override
    public void eliminarEstadoServicio(String id) {
        EstadoServicio estadoServicio = estadoServicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estado de servicio no encontrado con id: " + id));

        estadoServicioRepository.delete(estadoServicio);
    }

    private EstadoServicioResponse mapToResponse(EstadoServicio estadoServicio) {
        return new EstadoServicioResponse(
                estadoServicio.getId(),
                estadoServicio.getIdCita(),
                estadoServicio.getIdVehiculo(),
                estadoServicio.getEstado(),
                estadoServicio.getDescripcion(),
                estadoServicio.getFechaActualizacion()
        );
    }
}

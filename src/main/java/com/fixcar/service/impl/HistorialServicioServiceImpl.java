package com.fixcar.service.impl;

import com.fixcar.dto.HistorialServicioRequest;
import com.fixcar.dto.HistorialServicioResponse;
import com.fixcar.model.HistorialServicio;
import com.fixcar.repository.HistorialServicioRepository;
import com.fixcar.service.HistorialServicioService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HistorialServicioServiceImpl implements HistorialServicioService {

    private final HistorialServicioRepository historialServicioRepository;

    public HistorialServicioServiceImpl(HistorialServicioRepository historialServicioRepository) {
        this.historialServicioRepository = historialServicioRepository;
    }

    @Override
    public HistorialServicioResponse crearHistorialServicio(HistorialServicioRequest request) {
        HistorialServicio historialServicio = new HistorialServicio();
        historialServicio.setIdVehiculo(request.getIdVehiculo());
        historialServicio.setIdCita(request.getIdCita());
        historialServicio.setIdServicio(request.getIdServicio());
        historialServicio.setDescripcion(request.getDescripcion());
        historialServicio.setFechaRegistro(request.getFechaRegistro());
        historialServicio.setObservaciones(request.getObservaciones());
        historialServicio.setCostoFinal(request.getCostoFinal());

        HistorialServicio historialServicioGuardado = historialServicioRepository.save(historialServicio);
        return mapToResponse(historialServicioGuardado);
    }

    @Override
    public List<HistorialServicioResponse> listarHistorialesServicio() {
        return historialServicioRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public HistorialServicioResponse consultarHistorialServicio(String id) {
        HistorialServicio historialServicio = historialServicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Historial de servicio no encontrado con id: " + id));

        return mapToResponse(historialServicio);
    }

    @Override
    public HistorialServicioResponse actualizarHistorialServicio(String id, HistorialServicioRequest request) {
        HistorialServicio historialServicio = historialServicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Historial de servicio no encontrado con id: " + id));

        historialServicio.setIdVehiculo(request.getIdVehiculo());
        historialServicio.setIdCita(request.getIdCita());
        historialServicio.setIdServicio(request.getIdServicio());
        historialServicio.setDescripcion(request.getDescripcion());
        historialServicio.setFechaRegistro(request.getFechaRegistro());
        historialServicio.setObservaciones(request.getObservaciones());
        historialServicio.setCostoFinal(request.getCostoFinal());

        HistorialServicio historialServicioActualizado = historialServicioRepository.save(historialServicio);
        return mapToResponse(historialServicioActualizado);
    }

    @Override
    public void eliminarHistorialServicio(String id) {
        HistorialServicio historialServicio = historialServicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Historial de servicio no encontrado con id: " + id));

        historialServicioRepository.delete(historialServicio);
    }

    private HistorialServicioResponse mapToResponse(HistorialServicio historialServicio) {
        return new HistorialServicioResponse(
                historialServicio.getId(),
                historialServicio.getIdVehiculo(),
                historialServicio.getIdCita(),
                historialServicio.getIdServicio(),
                historialServicio.getDescripcion(),
                historialServicio.getFechaRegistro(),
                historialServicio.getObservaciones(),
                historialServicio.getCostoFinal()
        );
    }
}

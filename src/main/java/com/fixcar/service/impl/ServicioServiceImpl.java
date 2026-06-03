package com.fixcar.service.impl;

import com.fixcar.dto.ServicioRequest;
import com.fixcar.dto.ServicioResponse;
import com.fixcar.model.Servicio;
import com.fixcar.repository.ServicioRepository;
import com.fixcar.service.ServicioService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ServicioServiceImpl implements ServicioService {

    private final ServicioRepository servicioRepository;

    public ServicioServiceImpl(ServicioRepository servicioRepository) {
        this.servicioRepository = servicioRepository;
    }

    @Override
    public ServicioResponse crearServicio(ServicioRequest request) {
        Servicio servicio = new Servicio();
        servicio.setNombre(request.getNombre());
        servicio.setDescripcion(request.getDescripcion());
        servicio.setPrecio(request.getPrecio());
        servicio.setDuracionHoras(request.getDuracionHoras());

        Servicio servicioGuardado = servicioRepository.save(servicio);
        return mapToResponse(servicioGuardado);
    }

    @Override
    public List<ServicioResponse> listarServicios() {
        return servicioRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ServicioResponse consultarServicio(String id) {
        Servicio servicio = servicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado con id: " + id));

        return mapToResponse(servicio);
    }

    @Override
    public ServicioResponse actualizarServicio(String id, ServicioRequest request) {
        Servicio servicio = servicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado con id: " + id));

        servicio.setNombre(request.getNombre());
        servicio.setDescripcion(request.getDescripcion());
        servicio.setPrecio(request.getPrecio());
        servicio.setDuracionHoras(request.getDuracionHoras());

        Servicio servicioActualizado = servicioRepository.save(servicio);
        return mapToResponse(servicioActualizado);
    }

    @Override
    public void eliminarServicio(String id) {
        Servicio servicio = servicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado con id: " + id));

        servicioRepository.delete(servicio);
    }

    private ServicioResponse mapToResponse(Servicio servicio) {
        return new ServicioResponse(
                servicio.getId(),
                servicio.getNombre(),
                servicio.getDescripcion(),
                servicio.getPrecio(),
                servicio.getDuracionHoras()
        );
    }
}

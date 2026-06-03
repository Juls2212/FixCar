package com.fixcar.service.impl;

import com.fixcar.dto.VehiculoRequest;
import com.fixcar.dto.VehiculoResponse;
import com.fixcar.model.Vehiculo;
import com.fixcar.repository.VehiculoRepository;
import com.fixcar.service.VehiculoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VehiculoServiceImpl implements VehiculoService {

    private final VehiculoRepository vehiculoRepository;

    public VehiculoServiceImpl(VehiculoRepository vehiculoRepository) {
        this.vehiculoRepository = vehiculoRepository;
    }

    @Override
    public VehiculoResponse crearVehiculo(VehiculoRequest request) {
        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setPlaca(request.getPlaca());
        vehiculo.setMarca(request.getMarca());
        vehiculo.setModelo(request.getModelo());
        vehiculo.setAnio(request.getAnio());
        vehiculo.setColor(request.getColor());
        vehiculo.setIdUsuario(request.getIdUsuario());

        Vehiculo vehiculoGuardado = vehiculoRepository.save(vehiculo);
        return mapToResponse(vehiculoGuardado);
    }

    @Override
    public VehiculoResponse consultarVehiculo(String id) {
        Vehiculo vehiculo = vehiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehiculo no encontrado con id: " + id));

        return mapToResponse(vehiculo);
    }

    @Override
    public List<VehiculoResponse> listarVehiculos() {
        return vehiculoRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public VehiculoResponse actualizarVehiculo(String id, VehiculoRequest request) {
        Vehiculo vehiculo = vehiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehiculo no encontrado con id: " + id));

        vehiculo.setPlaca(request.getPlaca());
        vehiculo.setMarca(request.getMarca());
        vehiculo.setModelo(request.getModelo());
        vehiculo.setAnio(request.getAnio());
        vehiculo.setColor(request.getColor());
        vehiculo.setIdUsuario(request.getIdUsuario());

        Vehiculo vehiculoActualizado = vehiculoRepository.save(vehiculo);
        return mapToResponse(vehiculoActualizado);
    }

    @Override
    public void eliminarVehiculo(String id) {
        Vehiculo vehiculo = vehiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehiculo no encontrado con id: " + id));

        vehiculoRepository.delete(vehiculo);
    }

    private VehiculoResponse mapToResponse(Vehiculo vehiculo) {
        return new VehiculoResponse(
                vehiculo.getId(),
                vehiculo.getPlaca(),
                vehiculo.getMarca(),
                vehiculo.getModelo(),
                vehiculo.getAnio(),
                vehiculo.getColor(),
                vehiculo.getIdUsuario()
        );
    }
}

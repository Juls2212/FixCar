package com.fixcar.service;

import com.fixcar.dto.VehiculoRequest;
import com.fixcar.dto.VehiculoResponse;

import java.util.List;

public interface VehiculoService {

    VehiculoResponse crearVehiculo(VehiculoRequest request);

    VehiculoResponse consultarVehiculo(String id);

    List<VehiculoResponse> listarVehiculos();

    VehiculoResponse actualizarVehiculo(String id, VehiculoRequest request);

    void eliminarVehiculo(String id);
}

package com.fixcar.service;

import com.fixcar.dto.EstadoServicioRequest;
import com.fixcar.dto.EstadoServicioResponse;

import java.util.List;

public interface EstadoServicioService {

    EstadoServicioResponse crearEstadoServicio(EstadoServicioRequest request);

    List<EstadoServicioResponse> listarEstadosServicio();

    EstadoServicioResponse consultarEstadoServicio(String id);

    EstadoServicioResponse actualizarEstadoServicio(String id, EstadoServicioRequest request);

    void eliminarEstadoServicio(String id);
}

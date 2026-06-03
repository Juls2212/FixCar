package com.fixcar.service;

import com.fixcar.dto.HistorialServicioRequest;
import com.fixcar.dto.HistorialServicioResponse;

import java.util.List;

public interface HistorialServicioService {

    HistorialServicioResponse crearHistorialServicio(HistorialServicioRequest request);

    List<HistorialServicioResponse> listarHistorialesServicio();

    HistorialServicioResponse consultarHistorialServicio(String id);

    HistorialServicioResponse actualizarHistorialServicio(String id, HistorialServicioRequest request);

    void eliminarHistorialServicio(String id);
}

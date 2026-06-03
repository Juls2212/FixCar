package com.fixcar.service;

import com.fixcar.dto.ServicioRequest;
import com.fixcar.dto.ServicioResponse;

import java.util.List;

public interface ServicioService {

    ServicioResponse crearServicio(ServicioRequest request);

    List<ServicioResponse> listarServicios();

    ServicioResponse consultarServicio(String id);

    ServicioResponse actualizarServicio(String id, ServicioRequest request);

    void eliminarServicio(String id);
}

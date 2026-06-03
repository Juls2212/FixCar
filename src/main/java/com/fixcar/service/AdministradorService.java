package com.fixcar.service;

import com.fixcar.dto.AdministradorRequest;
import com.fixcar.dto.AdministradorResponse;

import java.util.List;

public interface AdministradorService {

    AdministradorResponse crearAdministrador(AdministradorRequest request);

    List<AdministradorResponse> listarAdministradores();

    AdministradorResponse consultarAdministrador(String id);

    AdministradorResponse actualizarAdministrador(String id, AdministradorRequest request);

    void eliminarAdministrador(String id);
}

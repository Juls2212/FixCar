package com.fixcar.service;

import com.fixcar.dto.MecanicoRequest;
import com.fixcar.dto.MecanicoResponse;

import java.util.List;

public interface MecanicoService {

    MecanicoResponse crearMecanico(MecanicoRequest request);

    List<MecanicoResponse> listarMecanicos();

    MecanicoResponse consultarMecanico(String id);

    MecanicoResponse actualizarMecanico(String id, MecanicoRequest request);

    void eliminarMecanico(String id);
}

package com.fixcar.service;

import com.fixcar.dto.ClienteRequest;
import com.fixcar.dto.ClienteResponse;

import java.util.List;

public interface ClienteService {

    ClienteResponse crearCliente(ClienteRequest request);

    List<ClienteResponse> listarClientes();

    ClienteResponse consultarCliente(String id);

    ClienteResponse actualizarCliente(String id, ClienteRequest request);

    void eliminarCliente(String id);
}

package com.fixcar.service;

import com.fixcar.dto.UsuarioRequest;
import com.fixcar.dto.UsuarioResponse;

import java.util.List;

public interface UsuarioService {

    UsuarioResponse crearUsuario(UsuarioRequest request);

    UsuarioResponse consultarUsuario(String id);

    List<UsuarioResponse> listarUsuarios();

    UsuarioResponse actualizarUsuario(String id, UsuarioRequest request);

    void eliminarUsuario(String id);
}

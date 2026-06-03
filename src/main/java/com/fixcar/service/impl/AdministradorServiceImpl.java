package com.fixcar.service.impl;

import com.fixcar.dto.AdministradorRequest;
import com.fixcar.dto.AdministradorResponse;
import com.fixcar.model.Administrador;
import com.fixcar.repository.AdministradorRepository;
import com.fixcar.service.AdministradorService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdministradorServiceImpl implements AdministradorService {

    private final AdministradorRepository administradorRepository;

    public AdministradorServiceImpl(AdministradorRepository administradorRepository) {
        this.administradorRepository = administradorRepository;
    }

    @Override
    public AdministradorResponse crearAdministrador(AdministradorRequest request) {
        Administrador administrador = new Administrador();
        administrador.setNombre(request.getNombre());
        administrador.setCorreo(request.getCorreo());
        administrador.setTelefono(request.getTelefono());
        administrador.setCargo(request.getCargo());

        Administrador administradorGuardado = administradorRepository.save(administrador);
        return mapToResponse(administradorGuardado);
    }

    @Override
    public List<AdministradorResponse> listarAdministradores() {
        return administradorRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AdministradorResponse consultarAdministrador(String id) {
        Administrador administrador = administradorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Administrador no encontrado con id: " + id));

        return mapToResponse(administrador);
    }

    @Override
    public AdministradorResponse actualizarAdministrador(String id, AdministradorRequest request) {
        Administrador administrador = administradorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Administrador no encontrado con id: " + id));

        administrador.setNombre(request.getNombre());
        administrador.setCorreo(request.getCorreo());
        administrador.setTelefono(request.getTelefono());
        administrador.setCargo(request.getCargo());

        Administrador administradorActualizado = administradorRepository.save(administrador);
        return mapToResponse(administradorActualizado);
    }

    @Override
    public void eliminarAdministrador(String id) {
        Administrador administrador = administradorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Administrador no encontrado con id: " + id));

        administradorRepository.delete(administrador);
    }

    private AdministradorResponse mapToResponse(Administrador administrador) {
        return new AdministradorResponse(
                administrador.getId(),
                administrador.getNombre(),
                administrador.getCorreo(),
                administrador.getTelefono(),
                administrador.getCargo()
        );
    }
}

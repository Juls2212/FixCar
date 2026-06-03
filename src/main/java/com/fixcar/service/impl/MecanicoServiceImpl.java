package com.fixcar.service.impl;

import com.fixcar.dto.MecanicoRequest;
import com.fixcar.dto.MecanicoResponse;
import com.fixcar.model.Mecanico;
import com.fixcar.repository.MecanicoRepository;
import com.fixcar.service.MecanicoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MecanicoServiceImpl implements MecanicoService {

    private final MecanicoRepository mecanicoRepository;

    public MecanicoServiceImpl(MecanicoRepository mecanicoRepository) {
        this.mecanicoRepository = mecanicoRepository;
    }

    @Override
    public MecanicoResponse crearMecanico(MecanicoRequest request) {
        Mecanico mecanico = new Mecanico();
        mecanico.setNombre(request.getNombre());
        mecanico.setCorreo(request.getCorreo());
        mecanico.setTelefono(request.getTelefono());
        mecanico.setEspecialidad(request.getEspecialidad());

        Mecanico mecanicoGuardado = mecanicoRepository.save(mecanico);
        return mapToResponse(mecanicoGuardado);
    }

    @Override
    public List<MecanicoResponse> listarMecanicos() {
        return mecanicoRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public MecanicoResponse consultarMecanico(String id) {
        Mecanico mecanico = mecanicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mecanico no encontrado con id: " + id));

        return mapToResponse(mecanico);
    }

    @Override
    public MecanicoResponse actualizarMecanico(String id, MecanicoRequest request) {
        Mecanico mecanico = mecanicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mecanico no encontrado con id: " + id));

        mecanico.setNombre(request.getNombre());
        mecanico.setCorreo(request.getCorreo());
        mecanico.setTelefono(request.getTelefono());
        mecanico.setEspecialidad(request.getEspecialidad());

        Mecanico mecanicoActualizado = mecanicoRepository.save(mecanico);
        return mapToResponse(mecanicoActualizado);
    }

    @Override
    public void eliminarMecanico(String id) {
        Mecanico mecanico = mecanicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mecanico no encontrado con id: " + id));

        mecanicoRepository.delete(mecanico);
    }

    private MecanicoResponse mapToResponse(Mecanico mecanico) {
        return new MecanicoResponse(
                mecanico.getId(),
                mecanico.getNombre(),
                mecanico.getCorreo(),
                mecanico.getTelefono(),
                mecanico.getEspecialidad()
        );
    }
}

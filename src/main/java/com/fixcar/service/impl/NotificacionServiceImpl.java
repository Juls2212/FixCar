package com.fixcar.service.impl;

import com.fixcar.dto.NotificacionRequest;
import com.fixcar.dto.NotificacionResponse;
import com.fixcar.model.Notificacion;
import com.fixcar.repository.NotificacionRepository;
import com.fixcar.service.NotificacionService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificacionServiceImpl implements NotificacionService {

    private final NotificacionRepository notificacionRepository;

    public NotificacionServiceImpl(NotificacionRepository notificacionRepository) {
        this.notificacionRepository = notificacionRepository;
    }

    @Override
    public NotificacionResponse crearNotificacion(NotificacionRequest request) {
        Notificacion notificacion = new Notificacion();
        notificacion.setIdUsuario(request.getIdUsuario());
        notificacion.setTitulo(request.getTitulo());
        notificacion.setMensaje(request.getMensaje());
        notificacion.setFechaEnvio(request.getFechaEnvio());
        notificacion.setLeida(request.getLeida());

        Notificacion notificacionGuardada = notificacionRepository.save(notificacion);
        return mapToResponse(notificacionGuardada);
    }

    @Override
    public List<NotificacionResponse> listarNotificaciones() {
        return notificacionRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public NotificacionResponse consultarNotificacion(String id) {
        Notificacion notificacion = notificacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notificacion no encontrada con id: " + id));

        return mapToResponse(notificacion);
    }

    @Override
    public NotificacionResponse actualizarNotificacion(String id, NotificacionRequest request) {
        Notificacion notificacion = notificacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notificacion no encontrada con id: " + id));

        notificacion.setIdUsuario(request.getIdUsuario());
        notificacion.setTitulo(request.getTitulo());
        notificacion.setMensaje(request.getMensaje());
        notificacion.setFechaEnvio(request.getFechaEnvio());
        notificacion.setLeida(request.getLeida());

        Notificacion notificacionActualizada = notificacionRepository.save(notificacion);
        return mapToResponse(notificacionActualizada);
    }

    @Override
    public void eliminarNotificacion(String id) {
        Notificacion notificacion = notificacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notificacion no encontrada con id: " + id));

        notificacionRepository.delete(notificacion);
    }

    private NotificacionResponse mapToResponse(Notificacion notificacion) {
        return new NotificacionResponse(
                notificacion.getId(),
                notificacion.getIdUsuario(),
                notificacion.getTitulo(),
                notificacion.getMensaje(),
                notificacion.getFechaEnvio(),
                notificacion.getLeida()
        );
    }
}

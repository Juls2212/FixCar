package com.fixcar.service;

import com.fixcar.dto.NotificacionRequest;
import com.fixcar.dto.NotificacionResponse;

import java.util.List;

public interface NotificacionService {

    NotificacionResponse crearNotificacion(NotificacionRequest request);

    List<NotificacionResponse> listarNotificaciones();

    NotificacionResponse consultarNotificacion(String id);

    NotificacionResponse actualizarNotificacion(String id, NotificacionRequest request);

    void eliminarNotificacion(String id);
}

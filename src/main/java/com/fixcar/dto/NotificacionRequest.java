package com.fixcar.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificacionRequest {

    private String idUsuario;
    private String titulo;
    private String mensaje;
    private String fechaEnvio;
    private Boolean leida;
}

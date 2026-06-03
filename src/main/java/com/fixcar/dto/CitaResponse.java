package com.fixcar.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CitaResponse {

    private String id;
    private String fecha;
    private String hora;
    private String descripcion;
    private String estado;
    private String idUsuario;
    private String idVehiculo;
}

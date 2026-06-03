package com.fixcar.dto;

import com.fixcar.model.EstadoCita;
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
    private EstadoCita estado;
    private String idUsuario;
    private String idVehiculo;
}

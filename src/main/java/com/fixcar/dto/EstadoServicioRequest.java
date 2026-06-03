package com.fixcar.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstadoServicioRequest {

    private String idCita;
    private String idVehiculo;
    private String estado;
    private String descripcion;
    private String fechaActualizacion;
}

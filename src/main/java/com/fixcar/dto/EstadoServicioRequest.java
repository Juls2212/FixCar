package com.fixcar.dto;

import com.fixcar.model.TipoEstadoServicio;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstadoServicioRequest {

    private String idCita;
    private String idVehiculo;
    private TipoEstadoServicio estado;
    private String descripcion;
    private String fechaActualizacion;
}

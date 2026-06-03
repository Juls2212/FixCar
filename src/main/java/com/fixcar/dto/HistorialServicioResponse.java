package com.fixcar.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistorialServicioResponse {

    private String id;
    private String idVehiculo;
    private String idCita;
    private String idServicio;
    private String descripcion;
    private String fechaRegistro;
    private String observaciones;
    private Double costoFinal;
}

package com.fixcar.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VehiculoResponse {

    private String id;
    private String placa;
    private String marca;
    private String modelo;
    private int anio;
    private String color;
    private String idUsuario;
}

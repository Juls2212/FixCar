package com.fixcar.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServicioRequest {

    private String nombre;
    private String descripcion;
    private Double precio;
    private Integer duracionHoras;
}
